package com.ProyectoReservas.service.interfaces;

import com.ProyectoReservas.dto.report.*;

import java.time.OffsetDateTime;
import java.util.List;

public interface ReportService {

    // 1. Ventas por viaje
    TripSalesReportResponse getTripSalesReport(Long tripId);

    // 2. Tickets de un pasajero en un rango de fechas
    List<PassengerTicketReportItem> getPassengerTicketsInDateRange(Long passengerId,
                                                                   OffsetDateTime start,
                                                                   OffsetDateTime end);

    // 3. Equipaje por viaje
    BaggageTripReportResponse getBaggageReportByTrip(Long tripId);

    // 4. Encomiendas por estado
    List<ParcelReportItem> getParcelsByStatus(String status);

    // 5. Incidentes por tipo y rango de fechas
    List<IncidentReportItem> getIncidentsByTypeAndDateRange(String type,
                                                            OffsetDateTime start,
                                                            OffsetDateTime end);

    // 6. Viajes asignados a un conductor en una fecha
    List<DriverAssignmentsReportItem> getDriverAssignmentsByDate(Long driverId,
                                                                 OffsetDateTime date);
}
