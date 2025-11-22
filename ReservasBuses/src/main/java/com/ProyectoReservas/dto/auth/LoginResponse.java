package com.ProyectoReservas.dto.auth;

import com.ProyectoReservas.domain.entities.Role;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class LoginResponse {

    private String token;
    private String tokenType;
    private Long userId;
    private String name;
    private Role role;
}

