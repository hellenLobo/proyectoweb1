package com.ProyectoReservas.service.interfaces;

import com.ProyectoReservas.dto.ticket.TicketPurchaseRequest;
import com.ProyectoReservas.dto.ticket.TicketResponse;

public interface TicketService {

    TicketResponse purchaseTicket(Long tripId, Integer seatNumber, TicketPurchaseRequest request);

    TicketResponse cancelTicket(Long ticketId);
}

