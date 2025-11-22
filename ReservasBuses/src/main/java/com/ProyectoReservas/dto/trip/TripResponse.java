package com.ProyectoReservas.dto.trip;

import lombok.Builder;
import lombok.Data;

import java.time.OffsetDateTime;

@Data
@Builder
public class TripResponse {
    private Long id;
    private Long routeId;
    private Long busId;

    private OffsetDateTime departureAt;
    private OffsetDateTime arrivalAt;

    private String status;
}


