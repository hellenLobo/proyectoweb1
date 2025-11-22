package com.ProyectoReservas.controller;

import com.ProyectoReservas.dto.trip.TripResponse;
import com.ProyectoReservas.dto.trip.TripSearchRequest;
import com.ProyectoReservas.service.interfaces.TripService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/trips")
@RequiredArgsConstructor
public class TripController {

    private final TripService tripService;

    @GetMapping
    @PreAuthorize("isAuthenticated()")
    public List<TripResponse> searchTrips(
            @RequestParam(required = false) Long routeId,
            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate departureDate
    ) {
        TripSearchRequest request = new TripSearchRequest();
        request.setRouteId(routeId);
        request.setDepartureDate(departureDate);

        return tripService.searchTrips(request);
    }

    @GetMapping("/{id}")
    @PreAuthorize("isAuthenticated()")
    public TripResponse getTripById(@PathVariable Long id) {
        return tripService.getTripById(id);
    }
}
