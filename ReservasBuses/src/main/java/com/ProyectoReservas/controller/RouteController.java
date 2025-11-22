package com.ProyectoReservas.controller;

import com.ProyectoReservas.dto.route.RouteResponse;
import com.ProyectoReservas.dto.route.StopResponse;
import com.ProyectoReservas.service.interfaces.RouteService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/routes")
@RequiredArgsConstructor
public class RouteController {

    private final RouteService routeService;

    @GetMapping
    @PreAuthorize("isAuthenticated()")
    public List<RouteResponse> getRoutes() {
        return routeService.getAllRoutes();
    }

    @GetMapping("/{id}/stops")
    @PreAuthorize("isAuthenticated()")
    public List<StopResponse> getStopsByRoute(@PathVariable("id") Long routeId) {
        return routeService.getStopsByRouteId(routeId);
    }
}
