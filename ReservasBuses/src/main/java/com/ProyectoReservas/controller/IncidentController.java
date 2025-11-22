package com.ProyectoReservas.controller;

import com.ProyectoReservas.domain.entities.IncidentType;
import com.ProyectoReservas.dto.incident.IncidentCreateRequest;
import com.ProyectoReservas.dto.incident.IncidentResponse;
import com.ProyectoReservas.service.interfaces.IncidentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.OffsetDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/incidents")
@RequiredArgsConstructor
public class IncidentController {

    private final IncidentService incidentService;

    // Crear incidente → cualquier autenticado
    @PostMapping
    @PreAuthorize("isAuthenticated()")
    public IncidentResponse create(@Valid @RequestBody IncidentCreateRequest request) {
        return incidentService.createIncident(request);
    }

    // Listar por tipo → autenticado
    @GetMapping
    @PreAuthorize("isAuthenticated()")
    public List<IncidentResponse> listByType(@RequestParam IncidentType type) {
        return incidentService.listByType(type);
    }

    // Buscar incidentes por rango de fechas → autenticado
    @GetMapping("/search")
    @PreAuthorize("isAuthenticated()")
    public List<IncidentResponse> search(
            @RequestParam IncidentType type,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) OffsetDateTime start,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) OffsetDateTime end
    ) {
        return incidentService.searchByTypeAndDate(type, start, end);
    }
}
