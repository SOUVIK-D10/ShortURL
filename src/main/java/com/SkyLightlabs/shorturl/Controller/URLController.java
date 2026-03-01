package com.SkyLightlabs.shorturl.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.SkyLightlabs.shorturl.DTO.URLAssignerDTO;
import com.SkyLightlabs.shorturl.DTO.URLTransferDTO;
import com.SkyLightlabs.shorturl.Exception.AuthorizationFailureException;
import com.SkyLightlabs.shorturl.Exception.GeneralException;
import com.SkyLightlabs.shorturl.Service.URLService;
import com.SkyLightlabs.shorturl.Service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/shorturl/my")
public class URLController {
    private URLService service;
    private UserService service2;

    @Autowired
    public URLController(URLService service, UserService service2) {
        this.service = service;
        this.service2 = service2;
    }

    @GetMapping("/all")
    public ResponseEntity<?> getLinks(
        @AuthenticationPrincipal UserDetails uds,
        @RequestParam(value="page",defaultValue = "0",required = false)
    Integer pageNo,@RequestParam(value="size",defaultValue = "10",required = false) Integer size,
    @RequestParam(value="sortby",defaultValue = "id",required = false) String sortby,
    @RequestParam(value="direction",defaultValue = "asc",required = false) String dir) throws AuthorizationFailureException{
        Sort sort = null;
        if(size > 10 || size < 1) size=10;
        if(dir.equalsIgnoreCase("desc")) sort = Sort.by(sortby).descending();
        else sort = Sort.by(sortby).ascending();
        int userId = service2.getUserId(uds.getUsername());
        return new ResponseEntity<>(service.getLinks(userId,pageNo,size,sort),HttpStatus.OK);
    }

    @GetMapping("/link")
    public ResponseEntity<?> getThatLink(
        @AuthenticationPrincipal UserDetails uds,
        @RequestParam(value="id",required = true) Integer id) throws GeneralException, AuthorizationFailureException{
            int userId = service2.getUserId(uds.getUsername());
            return new ResponseEntity<>(service.getLinkById(userId, id),HttpStatus.OK);
    }
    @PostMapping("/new")
    public ResponseEntity<?> newLink(
            @AuthenticationPrincipal UserDetails uds,
            @Valid @RequestBody URLAssignerDTO dto) throws GeneralException {
        int userId = service2.getUserId(uds.getUsername());
        return new ResponseEntity<>(service.create(userId, dto.url(), dto.customCode(), dto.expiration()),
                HttpStatus.CREATED);
    }

    @PutMapping("/modify")
    public ResponseEntity<?> oldLink(
            @AuthenticationPrincipal UserDetails uds,
            @Valid @RequestBody URLTransferDTO dto) throws GeneralException, AuthorizationFailureException {
        int userId = service2.getUserId(uds.getUsername());
        service.update(userId, dto);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @DeleteMapping("/delete")
    public ResponseEntity<?> delLink(
            @AuthenticationPrincipal UserDetails uds,
            @RequestParam(value = "id") Integer id) throws GeneralException, AuthorizationFailureException {
        int userId = service2.getUserId(uds.getUsername());
        service.delete(id, userId);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
