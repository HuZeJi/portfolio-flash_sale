package com.victorhugojimenez.identity.services;

import com.victorhugojimenez.identity.models.dto.UserRegisterDTO;
import com.victorhugojimenez.identity.models.dto.UserResponseDTO;


public interface AuthenticationService{
    UserResponseDTO registerUser(UserRegisterDTO userToRegister);
}
