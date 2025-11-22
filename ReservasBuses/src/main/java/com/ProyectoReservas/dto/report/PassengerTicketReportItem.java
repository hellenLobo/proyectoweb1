package com.ProyectoReservas.dto.report;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Data
@Builder
public class PassengerTicketReportItem {

    private Long ticketId;
    private Long tripId;
    private String routeCode;
    private String routeName;
    private OffsetDateTime departureAt;

    private String fromStopName;
    private String toStopName;

    private BigDecimal price;
    private String paymentMethod;
    private String status;
}
