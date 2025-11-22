package com.ProyectoReservas.service.interfaces;

import com.ProyectoReservas.dto.trip.TripResponse;
import com.ProyectoReservas.dto.trip.TripSearchRequest;

import java.util.List;

public interface TripService {

    List<TripResponse> searchTrips(TripSearchRequest request);

    TripResponse getTripById(Long id);
}

