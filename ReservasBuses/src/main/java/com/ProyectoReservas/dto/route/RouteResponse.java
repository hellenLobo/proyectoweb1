package com.ProyectoReservas.dto.route;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class RouteResponse {

    private Long id;
    private String code;
    private String name;
    private String origin;
    private String destination;
    private BigDecimal distanceKm;
    private Integer durationMin;
}

