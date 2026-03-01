package com.SkyLightlabs.shorturl.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.SkyLightlabs.shorturl.DTO.UserDTO;
import com.SkyLightlabs.shorturl.Exception.AuthorizationFailureException;
import com.SkyLightlabs.shorturl.Exception.GeneralException;
import com.SkyLightlabs.shorturl.Model.Users;
import com.SkyLightlabs.shorturl.Service.UserService;
@RestController
@RequestMapping("/shorturl/user")
public class UserController {
    private UserService service;
    @Autowired
    public UserController(UserService service){
        this.service=service;
    }
    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody Users user) throws GeneralException{
        return new ResponseEntity<>(service.register(user));
    }
    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@RequestBody UserDTO user) throws AuthorizationFailureException{
        return new ResponseEntity<>(service.login(user),HttpStatus.OK);
    }
    @PostMapping("/refresh")
    public ResponseEntity<?> refreshUser(@RequestHeader(value = "refresh-token",required = false) String refreshToken) throws AuthorizationFailureException{
        return new ResponseEntity<>(service.refresh(refreshToken),HttpStatus.OK);
    }
    @PostMapping("/logout")
    public ResponseEntity<?> logoutUser(@AuthenticationPrincipal UserDetails uds) throws AuthorizationFailureException{
        service.endSession(uds);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
