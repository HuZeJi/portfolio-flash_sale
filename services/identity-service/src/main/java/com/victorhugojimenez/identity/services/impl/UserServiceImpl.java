package com.victorhugojimenez.identity.services.impl;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.victorhugojimenez.identity.models.UserEntity;
import com.victorhugojimenez.identity.models.dto.UserRegisterDTO;
import com.victorhugojimenez.identity.models.dto.UserResponseDTO;
import com.victorhugojimenez.identity.repositories.UserRepository;
import com.victorhugojimenez.identity.services.UserService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
class UserServiceImpl implements UserService{

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    @Override
    public UserResponseDTO registerUser(UserRegisterDTO userToRegister){
        // TODO: add validations on models

        // TODO: sanitization of the data

        UserEntity newUser = UserEntity
            .builder()
            .email(userToRegister.getEmail())
            .passwordHash(passwordEncoder.encode(userToRegister.getPassword()))
            .role(userToRegister.getRole())
            .build();
        userRepository.save(newUser);

        return UserResponseDTO
            .builder()
            .email(newUser.getEmail())
            .id(newUser.getId())
            .role(newUser.getRole())
            .build();
    }
}
