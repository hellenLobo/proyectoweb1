package com.ProyectoReservas.dto.incident;

import lombok.Builder;
import lombok.Data;

import java.time.OffsetDateTime;

@Data
@Builder
public class IncidentResponse {

    private Long id;

    private String entityType;
    private Long entityId;

    private String type;
    private String note;

    private OffsetDateTime createdAt;
}

