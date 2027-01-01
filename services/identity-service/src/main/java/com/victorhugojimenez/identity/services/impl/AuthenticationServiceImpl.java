package com.victorhugojimenez.identity.services.impl;

import org.springframework.stereotype.Service;

import com.victorhugojimenez.identity.models.dto.UserRegisterDTO;
import com.victorhugojimenez.identity.models.dto.UserResponseDTO;
import com.victorhugojimenez.identity.services.AuthenticationService;
import com.victorhugojimenez.identity.services.UserService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
class AuthenticationServiceImpl implements AuthenticationService{

    private final UserService userService;

    @Override
    public UserResponseDTO registerUser(UserRegisterDTO userToRegister){
        return userService.registerUser(userToRegister);
    }
}
