package com.ProyectoReservas.dto.baggage;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class BaggageResponse {

    private Long id;
    private Long ticketId;
    private Long tripId;
    private BigDecimal weightKg;
    private BigDecimal fee;
    private String tagCode;
}

