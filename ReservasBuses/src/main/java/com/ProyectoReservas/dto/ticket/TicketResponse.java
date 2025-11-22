package com.ProyectoReservas.dto.ticket;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Data
@Builder
public class TicketResponse {

    private Long id;
    private Long tripId;
    private Long passengerId;
    private Integer seatNumber;
    private Long fromStopId;
    private Long toStopId;

    private BigDecimal price;
    private String paymentMethod;
    private String status;
    private OffsetDateTime purchasedAt;
}

