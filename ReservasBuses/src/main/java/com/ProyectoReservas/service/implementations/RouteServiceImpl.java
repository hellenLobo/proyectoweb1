package com.ProyectoReservas.service.implementations;

import com.ProyectoReservas.domain.entities.Route;
import com.ProyectoReservas.domain.entities.Stop;
import com.ProyectoReservas.domain.repositories.RouteRepository;
import com.ProyectoReservas.domain.repositories.StopRepository;
import com.ProyectoReservas.dto.route.RouteResponse;
import com.ProyectoReservas.dto.route.StopResponse;
import com.ProyectoReservas.exception.ResourceNotFoundException;
import com.ProyectoReservas.mapper.RouteMapper;
import com.ProyectoReservas.mapper.StopMapper;
import com.ProyectoReservas.service.interfaces.RouteService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;

@Service
@RequiredArgsConstructor
public class RouteServiceImpl implements RouteService {

    private final RouteRepository routeRepository;
    private final StopRepository stopRepository;
    private final RouteMapper routeMapper;
    private final StopMapper stopMapper;

    @Override
    public List<RouteResponse> getAllRoutes() {
        return routeRepository.findAll().stream()
                .map(routeMapper::toResponse)
                .toList();
    }

    @Override
    public List<StopResponse> getStopsByRouteId(Long routeId) {

        Route route = routeRepository.findById(routeId)
                .orElseThrow(() -> new ResourceNotFoundException("Route not found: " + routeId));

        return stopRepository.findAll().stream()
                .filter(stop -> {
                    Route stopRoute = stop.getRoute();
                    return stopRoute != null && stopRoute.getId().equals(route.getId());
                })
                .sorted(Comparator.comparing(Stop::getPosition))
                .map(stopMapper::toResponse)
                .toList();
    }
}
