package com.ProyectoReservas.dto.report;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Data
@Builder
public class TripSalesReportResponse {

    private Long tripId;
    private String routeCode;
    private String routeName;
    private OffsetDateTime departureAt;

    private long soldTickets;
    private BigDecimal totalRevenue;

    private Integer busCapacity;
    private long occupiedSeats;
    private Double occupancyPercent;
}

