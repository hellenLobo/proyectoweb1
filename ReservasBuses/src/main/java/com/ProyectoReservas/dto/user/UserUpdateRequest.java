package com.ProyectoReservas.dto.user;

import com.ProyectoReservas.domain.entities.Role;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UserUpdateRequest {

    @NotBlank(message = "name is required")
    @Size(max = 120, message = "name cannot exceed 120 characters")
    private String name;

    @Size(max = 20, message = "phone cannot exceed 20 characters")
    private String phone;

    @NotNull(message = "role is required")
    private Role role;
}

