package com.ProyectoReservas.service.interfaces;

import com.ProyectoReservas.dto.baggage.BaggageCreateRequest;
import com.ProyectoReservas.dto.baggage.BaggageResponse;
import com.ProyectoReservas.dto.baggage.BaggageUpdateRequest;

import java.util.List;

public interface BaggageService {

    BaggageResponse create(BaggageCreateRequest request);

    BaggageResponse update(Long id, BaggageUpdateRequest request);

    BaggageResponse get(Long id);

    List<BaggageResponse> getByTicket(Long ticketId);

    List<BaggageResponse> getByTrip(Long tripId);

    void delete(Long id);
}

