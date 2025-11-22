package com.ProyectoReservas.dto.hold;

import lombok.Builder;
import lombok.Data;

import java.time.OffsetDateTime;

@Data
@Builder
public class SeatHoldResponse {

    private Long id;
    private Long tripId;
    private Long userId;
    private Integer seatNumber;
    private OffsetDateTime expiresAt;
    private String status;
}

