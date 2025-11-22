package com.ProyectoReservas.dto.user;

import com.ProyectoReservas.domain.entities.Role;
import com.ProyectoReservas.domain.entities.UserStatus;
import lombok.Builder;
import lombok.Data;

import java.time.OffsetDateTime;

@Data
@Builder
public class UserResponse {

    private Long id;
    private String name;
    private String email;
    private String phone;
    private Role role;
    private UserStatus status;
    private OffsetDateTime createdAt;
}

