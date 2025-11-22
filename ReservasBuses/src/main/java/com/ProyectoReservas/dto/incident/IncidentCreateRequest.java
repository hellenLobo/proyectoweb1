package com.ProyectoReservas.dto.incident;

import com.ProyectoReservas.domain.entities.IncidentEntityType;
import com.ProyectoReservas.domain.entities.IncidentType;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class IncidentCreateRequest {

    @NotNull(message = "entityType is required")
    private IncidentEntityType entityType;

    @NotNull(message = "entityId is required")
    private Long entityId;

    @NotNull(message = "type is required")
    private IncidentType type;

    @Size(max = 2000, message = "note cannot exceed 2000 characters")
    private String note;
}

