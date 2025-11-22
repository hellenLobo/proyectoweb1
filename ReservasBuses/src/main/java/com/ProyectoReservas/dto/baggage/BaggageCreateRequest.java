package com.ProyectoReservas.dto.baggage;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class BaggageCreateRequest {

    @NotNull(message = "ticketId is required")
    private Long ticketId;

    private BigDecimal weightKg;

    private BigDecimal fee;

    @Size(max = 30, message = "tagCode cannot exceed 30 characters")
    private String tagCode;
}

