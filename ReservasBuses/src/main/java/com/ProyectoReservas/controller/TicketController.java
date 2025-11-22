package com.ProyectoReservas.controller;

import com.ProyectoReservas.dto.ticket.TicketPurchaseRequest;
import com.ProyectoReservas.dto.ticket.TicketResponse;
import com.ProyectoReservas.service.interfaces.TicketService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/trips")
@RequiredArgsConstructor
public class TicketController {

    private final TicketService ticketService;

    // Comprar ticket
    @PostMapping("/{tripId}/seats/{seatNumber}/tickets")
    @PreAuthorize("hasAnyRole('PASSENGER','CLERK','ADMIN')")
    public TicketResponse purchase(
            @PathVariable Long tripId,
            @PathVariable Integer seatNumber,
            @Valid @RequestBody TicketPurchaseRequest request
    ) {
        return ticketService.purchaseTicket(tripId, seatNumber, request);
    }

    // Cancelar ticket
    @PostMapping("/tickets/{ticketId}/cancel")
    @PreAuthorize("hasAnyRole('PASSENGER','CLERK','ADMIN')")
    public TicketResponse cancelTicket(@PathVariable Long ticketId) {
        return ticketService.cancelTicket(ticketId);
    }
}
