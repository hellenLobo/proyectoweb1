package com.ProyectoReservas.mapper;

import com.ProyectoReservas.domain.entities.Incident;
import com.ProyectoReservas.dto.incident.IncidentResponse;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface IncidentMapper {

    IncidentResponse toResponse(Incident incident);
}
