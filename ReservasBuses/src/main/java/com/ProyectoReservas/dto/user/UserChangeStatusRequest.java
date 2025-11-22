package com.ProyectoReservas.dto.user;

import com.ProyectoReservas.domain.entities.UserStatus;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UserChangeStatusRequest {

    @NotNull(message = "status is required")
    private UserStatus status;
}

