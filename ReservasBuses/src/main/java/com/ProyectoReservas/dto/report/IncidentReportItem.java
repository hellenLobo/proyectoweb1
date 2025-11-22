package com.ProyectoReservas.dto.report;

import lombok.Builder;
import lombok.Data;

import java.time.OffsetDateTime;

@Data
@Builder
public class IncidentReportItem {

    private Long id;
    private String entityType;
    private Long entityId;
    private String type;
    private String note;
    private OffsetDateTime createdAt;
}
