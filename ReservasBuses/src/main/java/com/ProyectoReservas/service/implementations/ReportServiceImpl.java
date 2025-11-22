package com.ProyectoReservas.service.implementations;

import com.ProyectoReservas.domain.entities.*;
import com.ProyectoReservas.domain.repositories.*;
import com.ProyectoReservas.dto.report.*;
import com.ProyectoReservas.exception.ResourceNotFoundException;
import com.ProyectoReservas.service.interfaces.ReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReportServiceImpl implements ReportService {

    private final TripRepository tripRepository;
    private final TicketRepository ticketRepository;
    private final BaggageRepository baggageRepository;
    private final ParcelRepository parcelRepository;
    private final IncidentRepository incidentRepository;
    private final AssignmentRepository assignmentRepository;

    // 1. Ventas por viaje
    @Override
    public TripSalesReportResponse getTripSalesReport(Long tripId) {

        Trip trip = tripRepository.findById(tripId)
                .orElseThrow(() -> new ResourceNotFoundException("Trip not found: " + tripId));

        List<Ticket> soldTickets = ticketRepository.findSoldTicketsByTrip(tripId);

        long soldCount = soldTickets.size();
        BigDecimal totalRevenue = soldTickets.stream()
                .map(Ticket::getPrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        long occupiedSeats = tripRepository.countOccupiedSeats(tripId);
        Integer capacity = trip.getBus() != null ? trip.getBus().getCapacity() : null;

        Double occupancyPercent = null;
        if (capacity != null && capacity > 0) {
            occupancyPercent = (occupiedSeats * 100.0) / capacity;
        }

        return TripSalesReportResponse.builder()
                .tripId(trip.getId())
                .routeCode(trip.getRoute().getCode())
                .routeName(trip.getRoute().getName())
                .departureAt(trip.getDepartureAt())
                .soldTickets(soldCount)
                .totalRevenue(totalRevenue)
                .busCapacity(capacity)
                .occupiedSeats(occupiedSeats)
                .occupancyPercent(occupancyPercent)
                .build();
    }

    // 2. Tickets de un pasajero en un rango de fechas
    @Override
    public List<PassengerTicketReportItem> getPassengerTicketsInDateRange(Long passengerId,
                                                                          OffsetDateTime start,
                                                                          OffsetDateTime end) {

        List<Ticket> tickets = ticketRepository.findTicketsByPassengerAndDateRange(passengerId, start, end);

        return tickets.stream()
                .map(tk -> PassengerTicketReportItem.builder()
                        .ticketId(tk.getId())
                        .tripId(tk.getTrip().getId())
                        .routeCode(tk.getTrip().getRoute().getCode())
                        .routeName(tk.getTrip().getRoute().getName())
                        .departureAt(tk.getTrip().getDepartureAt())
                        .fromStopName(tk.getFromStop() != null ? tk.getFromStop().getName() : null)
                        .toStopName(tk.getToStop() != null ? tk.getToStop().getName() : null)
                        .price(tk.getPrice())
                        .paymentMethod(tk.getPaymentMethod().name())
                        .status(tk.getStatus().name())
                        .build()
                )
                .toList();
    }

    // 3. Equipaje por viaje
    @Override
    public BaggageTripReportResponse getBaggageReportByTrip(Long tripId) {

        // filtrar en memoria por trip
        List<Baggage> allBaggage = baggageRepository.findAll();

        List<Baggage> baggageForTrip = allBaggage.stream()
                .filter(b -> b.getTicket() != null
                        && b.getTicket().getTrip() != null
                        && tripId.equals(b.getTicket().getTrip().getId()))
                .toList();

        long count = baggageForTrip.size();

        BigDecimal totalWeight = baggageForTrip.stream()
                .map(Baggage::getWeightKg)
                .filter(w -> w != null)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal totalFees = baggageForTrip.stream()
                .map(Baggage::getFee)
                .filter(f -> f != null)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return BaggageTripReportResponse.builder()
                .tripId(tripId)
                .baggageCount(count)
                .totalWeightKg(totalWeight)
                .totalFees(totalFees)
                .build();
    }

    // 4. Encomiendas por estado
    @Override
    public List<ParcelReportItem> getParcelsByStatus(String status) {

        ParcelStatus parcelStatus = ParcelStatus.valueOf(status);

        List<Parcel> parcels = parcelRepository.findByStatusOrdered(parcelStatus);

        return parcels.stream()
                .map(p -> ParcelReportItem.builder()
                        .id(p.getId())
                        .code(p.getCode())
                        .tripId(p.getTrip().getId())
                        .routeCode(p.getTrip().getRoute().getCode())
                        .routeName(p.getTrip().getRoute().getName())
                        .senderName(p.getSenderName())
                        .receiverName(p.getReceiverName())
                        .price(p.getPrice())
                        .status(p.getStatus().name())
                        .createdAt(p.getCreatedAt())
                        .build()
                )
                .toList();
    }

    // 5. Incidentes por tipo y rango de fechas
    @Override
    public List<IncidentReportItem> getIncidentsByTypeAndDateRange(String type,
                                                                   OffsetDateTime start,
                                                                   OffsetDateTime end) {

        IncidentType incidentType = IncidentType.valueOf(type);

        List<Incident> incidents = incidentRepository.findByTypeAndDateRange(incidentType, start, end);

        return incidents.stream()
                .map(i -> IncidentReportItem.builder()
                        .id(i.getId())
                        .entityType(i.getEntityType().name())
                        .entityId(i.getEntityId())
                        .type(i.getType().name())
                        .note(i.getNote())
                        .createdAt(i.getCreatedAt())
                        .build()
                )
                .toList();
    }

    // 6. Viajes asignados a un conductor en una fecha
    @Override
    public List<DriverAssignmentsReportItem> getDriverAssignmentsByDate(Long driverId,
                                                                        OffsetDateTime date) {

        List<Assignment> assignments = assignmentRepository.findByDriverAndDate(driverId, date);

        return assignments.stream()
                .map(a -> DriverAssignmentsReportItem.builder()
                        .assignmentId(a.getId())
                        .tripId(a.getTrip().getId())
                        .routeCode(a.getTrip().getRoute().getCode())
                        .routeName(a.getTrip().getRoute().getName())
                        .departureAt(a.getTrip().getDepartureAt())
                        .checklistOk(a.getChecklistOk())
                        .build()
                )
                .toList();
    }
}
