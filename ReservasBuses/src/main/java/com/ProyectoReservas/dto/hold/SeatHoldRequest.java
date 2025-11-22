package com.ProyectoReservas.dto.hold;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class SeatHoldRequest {

    @NotNull(message = "userId is required")
    private Long userId;
}


