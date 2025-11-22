package com.ProyectoReservas.controller;

import com.ProyectoReservas.dto.baggage.BaggageCreateRequest;
import com.ProyectoReservas.dto.baggage.BaggageResponse;
import com.ProyectoReservas.dto.baggage.BaggageUpdateRequest;
import com.ProyectoReservas.service.interfaces.BaggageService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/baggage")
@RequiredArgsConstructor
public class BaggageController {

    private final BaggageService baggageService;

    // Registrar equipaje
    @PostMapping
    @PreAuthorize("hasAnyRole('CLERK','ADMIN')")
    public BaggageResponse create(@Valid @RequestBody BaggageCreateRequest request) {
        return baggageService.create(request);
    }

    // Editar equipaje
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('CLERK','ADMIN')")
    public BaggageResponse update(@PathVariable Long id,
                                  @Valid @RequestBody BaggageUpdateRequest request) {
        return baggageService.update(id, request);
    }

    // Ver equipaje (autenticado)
    @GetMapping("/{id}")
    @PreAuthorize("isAuthenticated()")
    public BaggageResponse get(@PathVariable Long id) {
        return baggageService.get(id);
    }

    // Ver equipaje por ticket
    @GetMapping("/ticket/{ticketId}")
    @PreAuthorize("isAuthenticated()")
    public List<BaggageResponse> getByTicket(@PathVariable Long ticketId) {
        return baggageService.getByTicket(ticketId);
    }

    // Ver equipaje por viaje
    @GetMapping("/trip/{tripId}")
    @PreAuthorize("isAuthenticated()")
    public List<BaggageResponse> getByTrip(@PathVariable Long tripId) {
        return baggageService.getByTrip(tripId);
    }

    // Eliminar equipaje
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('CLERK','ADMIN')")
    public void delete(@PathVariable Long id) {
        baggageService.delete(id);
    }
}
