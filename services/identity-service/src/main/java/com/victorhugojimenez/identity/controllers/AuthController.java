package com.victorhugojimenez.identity.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.victorhugojimenez.identity.models.dto.UserRegisterDTO;
import com.victorhugojimenez.identity.models.dto.UserResponseDTO;
import com.victorhugojimenez.identity.services.AuthenticationService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController{

    private final AuthenticationService authenticationService;

    @PostMapping("/register")
    public ResponseEntity<UserResponseDTO> registerUser(
        @RequestBody UserRegisterDTO userToRegister
    ){
        return ResponseEntity
            .status(HttpStatus.CREATED)
            .body(authenticationService.registerUser(userToRegister));
    }

    @PostMapping("/login")
    public void loginUser(){}
}
