package com.victorhugojimenez.identity.models.dto;

import java.util.UUID;

import com.victorhugojimenez.identity.models.Role;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

@AllArgsConstructor
@Builder
@Getter
public class UserResponseDTO {
    private UUID id;
    private String email;
    private Role role;
}
