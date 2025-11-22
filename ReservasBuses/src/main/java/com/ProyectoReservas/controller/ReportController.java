package com.ProyectoReservas.controller;

import com.ProyectoReservas.dto.report.*;
import com.ProyectoReservas.service.interfaces.ReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.OffsetDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/reports")
@RequiredArgsConstructor
public class ReportController {

    private final ReportService reportService;

    // Ventas por viaje
    @GetMapping("/sales/trip/{tripId}")
    @PreAuthorize("hasAnyRole('ADMIN','CLERK','DISPATCHER')")
    public TripSalesReportResponse getTripSales(@PathVariable Long tripId) {
        return reportService.getTripSalesReport(tripId);
    }

    // Tickets de un pasajero en un rango de fechas
    @GetMapping("/tickets/passenger/{passengerId}")
    @PreAuthorize("hasAnyRole('ADMIN','CLERK','DISPATCHER')")
    public List<PassengerTicketReportItem> getPassengerTickets(
            @PathVariable Long passengerId,
            @RequestParam("start")
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) OffsetDateTime start,
            @RequestParam("end")
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) OffsetDateTime end
    ) {
        return reportService.getPassengerTicketsInDateRange(passengerId, start, end);
    }

    // Equipaje por viaje
    @GetMapping("/baggage/trip/{tripId}")
    @PreAuthorize("hasAnyRole('ADMIN','CLERK','DISPATCHER')")
    public BaggageTripReportResponse getBaggageByTrip(@PathVariable Long tripId) {
        return reportService.getBaggageReportByTrip(tripId);
    }

    // Encomiendas por estado
    @GetMapping("/parcels")
    @PreAuthorize("hasAnyRole('ADMIN','CLERK','DISPATCHER')")
    public List<ParcelReportItem> getParcelsByStatus(@RequestParam("status") String status) {
        return reportService.getParcelsByStatus(status);
    }

    // Incidentes por tipo y fecha
    @GetMapping("/incidents")
    @PreAuthorize("hasAnyRole('ADMIN','CLERK','DISPATCHER')")
    public List<IncidentReportItem> getIncidents(
            @RequestParam("type") String type,
            @RequestParam("start")
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) OffsetDateTime start,
            @RequestParam("end")
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) OffsetDateTime end
    ) {
        return reportService.getIncidentsByTypeAndDateRange(type, start, end);
    }

    // Viajes asignados a un conductor
    @GetMapping("/assignments/driver/{driverId}")
    @PreAuthorize("hasAnyRole('ADMIN','CLERK','DISPATCHER')")
    public List<DriverAssignmentsReportItem> getDriverAssignments(
            @PathVariable Long driverId,
            @RequestParam("date")
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) OffsetDateTime date
    ) {
        return reportService.getDriverAssignmentsByDate(driverId, date);
    }
}
