package com.ProyectoReservas.controller;

import com.ProyectoReservas.dto.hold.SeatHoldRequest;
import com.ProyectoReservas.dto.hold.SeatHoldResponse;
import com.ProyectoReservas.service.interfaces.SeatHoldService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/trips")
@RequiredArgsConstructor
public class SeatHoldController {

    private final SeatHoldService seatHoldService;

    @PostMapping("/{tripId}/seats/{seatNumber}/hold")
    @PreAuthorize("hasAnyRole('PASSENGER','CLERK','ADMIN')")
    public SeatHoldResponse createHold(
            @PathVariable Long tripId,
            @PathVariable Integer seatNumber,
            @Valid @RequestBody SeatHoldRequest request
    ) {
        return seatHoldService.createHold(tripId, seatNumber, request);
    }
}
