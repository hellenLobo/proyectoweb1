package com.ProyectoReservas.dto.trip;

import lombok.Data;
import java.time.LocalDate;

@Data
public class TripSearchRequest {

    private Long routeId;
    private LocalDate departureDate;
}


