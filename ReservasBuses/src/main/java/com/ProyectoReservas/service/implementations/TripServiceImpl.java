package com.ProyectoReservas.service.implementations;

import com.ProyectoReservas.domain.entities.Trip;
import com.ProyectoReservas.domain.repositories.TripRepository;
import com.ProyectoReservas.dto.trip.TripResponse;
import com.ProyectoReservas.dto.trip.TripSearchRequest;
import com.ProyectoReservas.exception.ResourceNotFoundException;
import com.ProyectoReservas.mapper.TripMapper;
import com.ProyectoReservas.service.interfaces.TripService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TripServiceImpl implements TripService {

    private final TripRepository tripRepository;
    private final TripMapper tripMapper;

    @Override
    public List<TripResponse> searchTrips(TripSearchRequest request) {

        Long routeId = request.getRouteId();
        LocalDate departureDate = request.getDepartureDate();

        return tripRepository.findAll().stream()
                .filter(trip -> {
                    boolean matchesRoute = (routeId == null) ||
                            trip.getRoute() != null && trip.getRoute().getId().equals(routeId);

                    boolean matchesDate = (departureDate == null) ||
                            (trip.getDepartureAt() != null &&
                                    trip.getDepartureAt().toLocalDate().equals(departureDate));

                    return matchesRoute && matchesDate;
                })
                .map(tripMapper::toResponse)
                .toList();
    }

    @Override
    public TripResponse getTripById(Long id) {
        Trip trip = tripRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Trip not found with id: " + id));
        return tripMapper.toResponse(trip);
    }
}

