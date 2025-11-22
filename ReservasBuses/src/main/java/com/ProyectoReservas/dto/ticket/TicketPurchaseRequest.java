package com.ProyectoReservas.dto.ticket;

import com.ProyectoReservas.domain.entities.PaymentMethod;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class TicketPurchaseRequest {

    @NotNull(message = "userId is required")
    private Long userId;

    @NotNull(message = "fromStopId is required")
    private Long fromStopId;

    @NotNull(message = "toStopId is required")
    private Long toStopId;

    @NotNull(message = "paymentMethod is required")
    private PaymentMethod paymentMethod;
}
