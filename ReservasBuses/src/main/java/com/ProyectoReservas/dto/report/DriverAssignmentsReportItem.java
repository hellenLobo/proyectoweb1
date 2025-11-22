package com.ProyectoReservas.dto.report;

import lombok.Builder;
import lombok.Data;

import java.time.OffsetDateTime;

@Data
@Builder
public class DriverAssignmentsReportItem {

    private Long assignmentId;
    private Long tripId;
    private String routeCode;
    private String routeName;
    private OffsetDateTime departureAt;

    private Boolean checklistOk;
}
