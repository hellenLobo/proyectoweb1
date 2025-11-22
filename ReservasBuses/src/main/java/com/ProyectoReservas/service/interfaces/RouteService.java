package com.ProyectoReservas.service.interfaces;

import com.ProyectoReservas.dto.route.RouteResponse;
import com.ProyectoReservas.dto.route.StopResponse;

import java.util.List;

public interface RouteService {

    List<RouteResponse> getAllRoutes();

    List<StopResponse> getStopsByRouteId(Long routeId);
}


