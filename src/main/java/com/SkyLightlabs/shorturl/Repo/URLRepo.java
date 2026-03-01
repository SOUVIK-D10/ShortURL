package com.SkyLightlabs.shorturl.Repo;


import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;


import com.SkyLightlabs.shorturl.DTO.UrlDTO;
import com.SkyLightlabs.shorturl.Model.URL;

import jakarta.transaction.Transactional;
@Repository
public interface URLRepo extends JpaRepository<URL, Integer> {

    Optional<URL> findByShortCode(String shortCode);
    Page<UrlDTO> findByUserIdAndDeleted(int userId,Pageable p,boolean deleted);
    boolean existsByShortCode(String shortCode);
    Optional<URL> findByUserIdAndId(int userid,int id);
    int countByUserIdAndDeleted(int userid,boolean deleted);
    Optional<URL> findByShortCodeAndDeletedAndActive(String code,boolean deleted,boolean active);
    @Transactional
    @Modifying
    @Query("UPDATE URL u SET u.clickCount = u.clickCount + 1 WHERE u.id = :id")
    void click(int id);
    @Transactional
    @Modifying
    @Query("UPDATE URL u SET u.deleted = true,u.active = false WHERE u.id = :id")
    void softDelete(int id);
}
