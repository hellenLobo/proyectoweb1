package com.ProyectoReservas.dto.baggage;

import jakarta.validation.constraints.Size;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class BaggageUpdateRequest {

    private BigDecimal weightKg;
    private BigDecimal fee;

    @Size(max = 30)
    private String tagCode;
}

