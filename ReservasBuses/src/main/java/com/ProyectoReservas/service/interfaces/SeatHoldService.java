package com.ProyectoReservas.service.interfaces;

import com.ProyectoReservas.dto.hold.SeatHoldRequest;
import com.ProyectoReservas.dto.hold.SeatHoldResponse;

public interface SeatHoldService {

    SeatHoldResponse createHold(Long tripId, Integer seatNumber, SeatHoldRequest request);
}

