package com.ProyectoReservas.dto.user;

import com.ProyectoReservas.domain.entities.Role;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UserCreateRequest {

    @NotBlank(message = "name is required")
    @Size(max = 120, message = "name cannot exceed 120 characters")
    private String name;

    @NotBlank(message = "email is required")
    @Email(message = "email must be valid")
    @Size(max = 180, message = "email cannot exceed 180 characters")
    private String email;

    @Size(max = 20, message = "phone cannot exceed 20 characters")
    private String phone;

    @NotNull(message = "role is required")
    private Role role;

    @NotBlank(message = "password is required")
    @Size(min = 6, max = 255, message = "password must be between 6 and 255 characters")
    private String password; // se guardará en passwordHash
}

