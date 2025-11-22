package com.ProyectoReservas.dto.route;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class StopResponse {

    private Long id;
    private Long routeId;
    private String name;
    private Integer position;
    private BigDecimal lat;
    private BigDecimal lng;
}


