package com.SkyLightlabs.shorturl.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.SkyLightlabs.shorturl.Exception.GeneralException;
import com.SkyLightlabs.shorturl.Service.URLService;
@RestController
@RequestMapping("/shorturl")
public class RedirectController {
    private URLService service;
    @Autowired
    public RedirectController(URLService service) {
        this.service = service;
    }
    @GetMapping("/{code}")
    public ResponseEntity<?> redirect(@PathVariable String code) throws GeneralException{
        return service.redirect(code);
    }
}
