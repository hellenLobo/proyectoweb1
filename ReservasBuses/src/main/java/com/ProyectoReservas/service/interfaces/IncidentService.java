package com.ProyectoReservas.service.interfaces;

import com.ProyectoReservas.domain.entities.IncidentType;
import com.ProyectoReservas.dto.incident.IncidentCreateRequest;
import com.ProyectoReservas.dto.incident.IncidentResponse;

import java.time.OffsetDateTime;
import java.util.List;

public interface IncidentService {

    IncidentResponse createIncident(IncidentCreateRequest request);

    List<IncidentResponse> listByType(IncidentType type);

    List<IncidentResponse> searchByTypeAndDate(
            IncidentType type,
            OffsetDateTime start,
            OffsetDateTime end
    );
}

