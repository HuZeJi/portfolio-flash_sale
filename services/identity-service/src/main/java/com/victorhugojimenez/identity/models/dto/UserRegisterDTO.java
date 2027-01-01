package com.victorhugojimenez.identity.models.dto;

import com.victorhugojimenez.identity.models.Role;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
public class UserRegisterDTO {
    /*email, password, role */
    private String email;
    private String password;
    private Role role;
}
