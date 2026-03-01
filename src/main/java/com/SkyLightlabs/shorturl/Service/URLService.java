package com.SkyLightlabs.shorturl.Service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.SkyLightlabs.shorturl.DTO.SingleUrlDTO;
import com.SkyLightlabs.shorturl.DTO.URLTransferDTO;
import com.SkyLightlabs.shorturl.DTO.UrlDTO;
import com.SkyLightlabs.shorturl.Exception.AuthorizationFailureException;
import com.SkyLightlabs.shorturl.Exception.GeneralException;
import com.SkyLightlabs.shorturl.Model.URL;
import com.SkyLightlabs.shorturl.Repo.URLRepo;
import com.SkyLightlabs.shorturl.Standards.Base62Util;
import com.SkyLightlabs.shorturl.Standards.Time;

@Service
public class URLService {

    private final URLRepo db;

    @Autowired
    public URLService(URLRepo db) {
        this.db = db;
    }

    public String create(int userId, String longUrl, String customCode, LocalDateTime expiry)
            throws GeneralException {
        if (expiry == null)
            expiry = Time.now().plusDays(21);
        if (db.countByUserIdAndDeleted(userId, false) >= 10)
            throw new GeneralException("429:Too many Links");
        URL url = new URL();
        url.setUserId(userId)
                .setLongUrl(longUrl)
                .setCreatedAt(Time.now())
                .setExpiresAt(expiry)
                .setClickCount(0)
                .setActive(true)
                .setDeleted(false)
                .setCustom(customCode != null);
        url = db.save(url);
        String shortCode = (customCode != null)
                ? customCode
                : Base62Util.encode(url.getId());
        if (db.existsByShortCode(shortCode))
            throw new GeneralException("409: Short code already exists");
        url.setShortCode(shortCode);
        db.save(url);
        return shortCode;
    }

    @CacheEvict(value = "redirectCache", key = "#result")
    public String update(int userid, URLTransferDTO dto) throws AuthorizationFailureException, GeneralException {
        URL url = db.findByUserIdAndId(userid, dto.id())
                .filter(u -> !u.isDeleted())
                .orElseThrow(() -> new AuthorizationFailureException("Wrong URL Id/ User is not permitted to use it."));
        String oldCode = url.getShortCode();
        url.setActive(dto.active())
                .setLongUrl(dto.longUrl())
                .setExpiresAt(dto.expiresAt());
        if (dto.custom()) {
            if (dto.shortCode() == null || dto.shortCode().equals(url.getShortCode()))
                throw new GeneralException("400:Either empty entry/same code");
            if (db.existsByShortCode(dto.shortCode()))
                throw new GeneralException("409:Short Code already exists");
            url.setShortCode(dto.shortCode());
        }
        db.save(url);
        return oldCode;
    }

    @CacheEvict(value = "redirectCache", key = "#result")
    public String delete(Integer id, int userid) throws GeneralException, AuthorizationFailureException {
        if (id == null)
            throw new GeneralException("400:Invalid request");
        URL url = db.findByUserIdAndId(userid, id)
                .filter(u -> !u.isDeleted())
                .orElseThrow(() -> new AuthorizationFailureException("Wrong URL Id/ User is not permitted to use it."));
        url.setDeleted(true);
        return db.save(url).getShortCode();
    }

    public List<UrlDTO> getLinks(int userid, int pageNo, int size, Sort sort) {
        Pageable p = PageRequest.of(pageNo, size, sort);
        Page<UrlDTO> dtos = db.findByUserIdAndDeleted(userid, p, false);
        return dtos.getContent();
    }

    public SingleUrlDTO getLinkById(int userId, Integer id) throws GeneralException, AuthorizationFailureException {
        URL url = db.findByUserIdAndId(userId, id)
                .filter(u -> !u.isDeleted())
                .orElseThrow(() -> new AuthorizationFailureException("Wrong URL Id/ User is not permitted to use it."));
        return new SingleUrlDTO(
                url.getId(),
                url.getLongUrl(),
                url.getShortCode(),
                url.getCreatedAt(),
                url.getExpiresAt(),
                url.getClickCount(),
                url.isActive(),
                url.isCustom());
    }

    @Cacheable(value = "redirectCache", key = "#code")
    public URL getRedirectUrl(String code) throws GeneralException {
        return db.findByShortCodeAndDeletedAndActive(code, false, true)
                .orElseThrow(() -> new GeneralException("404: Not found"));
    }

    public ResponseEntity<Void> redirect(String code) throws GeneralException {
        URL url = getRedirectUrl(code);
        if (url.getExpiresAt() != null &&
                url.getExpiresAt().isBefore(Time.now()))
            throw new GeneralException("404: Expired");
        db.click(url.getId());
        return ResponseEntity
                .status(HttpStatus.FOUND)
                .header("Location", url.getLongUrl())
                .build();
    }
}
