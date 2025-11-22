package com.ProyectoReservas.service.implementations;

import com.ProyectoReservas.domain.entities.*;
import com.ProyectoReservas.domain.repositories.*;
import com.ProyectoReservas.dto.ticket.TicketPurchaseRequest;
import com.ProyectoReservas.dto.ticket.TicketResponse;
import com.ProyectoReservas.exception.ConflictException;
import com.ProyectoReservas.exception.ResourceNotFoundException;
import com.ProyectoReservas.exception.UnprocessableEntityException;
import com.ProyectoReservas.mapper.TicketMapper;
import com.ProyectoReservas.service.interfaces.TicketService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TicketServiceImpl implements TicketService {

    private final TripRepository tripRepository;
    private final UserRepository userRepository;
    private final SeatRepository seatRepository;
    private final StopRepository stopRepository;
    private final FareRuleRepository fareRuleRepository;
    private final SeatHoldRepository seatHoldRepository;
    private final TicketRepository ticketRepository;
    private final TicketMapper ticketMapper;

    @Override
    public TicketResponse purchaseTicket(Long tripId, Integer seatNumber, TicketPurchaseRequest request) {

        // 1. Validar trip
        Trip trip = tripRepository.findById(tripId)
                .orElseThrow(() -> new ResourceNotFoundException("Trip not found: " + tripId));

        // 2. Validar pasajero
        User passenger = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + request.getUserId()));

        // 3. Validar seat within bus
        Seat seat = seatRepository.findByBusIdAndNumber(trip.getBus().getId(), seatNumber)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Seat " + seatNumber + " not found in bus " + trip.getBus().getId()));

        // 4. Validar stops
        Stop fromStop = stopRepository.findById(request.getFromStopId())
                .orElseThrow(() -> new ResourceNotFoundException("From stop not found"));

        Stop toStop = stopRepository.findById(request.getToStopId())
                .orElseThrow(() -> new ResourceNotFoundException("To stop not found"));

        if (!fromStop.getRoute().getId().equals(trip.getRoute().getId()) ||
                !toStop.getRoute().getId().equals(trip.getRoute().getId())) {
            throw new ConflictException("Stops do not belong to trip route");
        }

        if (fromStop.getPosition() >= toStop.getPosition()) {
            throw new ConflictException("Invalid travel segment");
        }

        // 5. Validar Hold activo
        boolean hasHold = seatHoldRepository.isSeatHeld(tripId, seatNumber);
        if (!hasHold) {
            throw new ConflictException("Seat is not held or hold expired");
        }

        // 6. Validar superposición con tickets vendidos
        List<Ticket> sold = ticketRepository.findSoldTicketsByTrip(tripId);

        for (Ticket tk : sold) {
            boolean overlap =
                    fromStop.getPosition() < tk.getToStop().getPosition() &&
                            toStop.getPosition() > tk.getFromStop().getPosition();

            if (overlap) {
                throw new ConflictException("Seat already sold for an overlapping segment.");
            }
        }

        // 7. Precio desde FareRule
        FareRule rule = fareRuleRepository.findFareBetweenStops(
                trip.getRoute().getId(),
                fromStop.getId(),
                toStop.getId()
        );

        if (rule == null) {
            throw new ResourceNotFoundException("FareRule not found for segment.");
        }

        BigDecimal price = rule.getBasePrice();

        // 8. Crear Ticket
        Ticket ticket = Ticket.builder()
                .trip(trip)
                .passenger(passenger)
                .seatNumber(seatNumber)
                .fromStop(fromStop)
                .toStop(toStop)
                .price(price)
                .paymentMethod(request.getPaymentMethod())
                .status(TicketStatus.SOLD)
                .purchasedAt(OffsetDateTime.now())
                .build();

        ticketRepository.save(ticket);

        // 9. Consumir HOLD
        SeatHold hold = seatHoldRepository.findByTripIdAndStatus(tripId, HoldStatus.HOLD)
                .stream()
                .filter(h -> h.getSeatNumber().equals(seatNumber))
                .findFirst()
                .orElse(null);

        if (hold != null) {
            hold.setStatus(HoldStatus.EXPIRED);
            seatHoldRepository.save(hold);
        }

        return ticketMapper.toResponse(ticket);
    }

    @Override
    public TicketResponse cancelTicket(Long ticketId) {
        Ticket ticket = ticketRepository.findById(ticketId)
                .orElseThrow(() -> new ResourceNotFoundException("Ticket not found: " + ticketId));

        if (ticket.getStatus() != TicketStatus.SOLD) {
            throw new UnprocessableEntityException("Only SOLD tickets can be cancelled");
        }

        ticket.setStatus(TicketStatus.CANCELLED);
        ticketRepository.save(ticket);

        return ticketMapper.toResponse(ticket);
    }
}

