package com.ProyectoReservas.service.implementations;

import com.ProyectoReservas.domain.entities.*;
import com.ProyectoReservas.domain.repositories.SeatHoldRepository;
import com.ProyectoReservas.domain.repositories.SeatRepository;
import com.ProyectoReservas.domain.repositories.TripRepository;
import com.ProyectoReservas.domain.repositories.UserRepository;
import com.ProyectoReservas.dto.hold.SeatHoldRequest;
import com.ProyectoReservas.dto.hold.SeatHoldResponse;
import com.ProyectoReservas.exception.ConflictException;
import com.ProyectoReservas.exception.ResourceNotFoundException;
import com.ProyectoReservas.mapper.SeatHoldMapper;
import com.ProyectoReservas.service.interfaces.SeatHoldService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;

@Service
@RequiredArgsConstructor
public class SeatHoldServiceImpl implements SeatHoldService {

    private final TripRepository tripRepository;
    private final UserRepository userRepository;
    private final SeatRepository seatRepository;
    private final SeatHoldRepository seatHoldRepository;
    private final SeatHoldMapper seatHoldMapper;

    @Override
    public SeatHoldResponse createHold(Long tripId, Integer seatNumber, SeatHoldRequest request) {

        // 1. Validar trip existe
        Trip trip = tripRepository.findById(tripId)
                .orElseThrow(() -> new ResourceNotFoundException("Trip not found: " + tripId));

        // 2. Validar usuario
        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + request.getUserId()));

        // 3. Validar que el asiento pertenezca al bus del trip
        Seat seat = seatRepository.findByBusIdAndNumber(trip.getBus().getId(), seatNumber)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Seat %d not found in bus %d".formatted(seatNumber, trip.getBus().getId()))
                );

        // 4. Validar hold activo
        boolean isHeld = seatHoldRepository.isSeatHeld(tripId, seatNumber);

        if (isHeld) {
            throw new ConflictException("Seat %d is already on HOLD".formatted(seatNumber));
        }

        // 5. Crear nuevo HOLD
        SeatHold hold = SeatHold.builder()
                .trip(trip)
                .user(user)
                .seatNumber(seatNumber)
                .expiresAt(OffsetDateTime.now().plusMinutes(10))
                .status(HoldStatus.HOLD)
                .build();

        seatHoldRepository.save(hold);

        return seatHoldMapper.toResponse(hold);
    }
}

