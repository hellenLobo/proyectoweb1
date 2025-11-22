package com.ProyectoReservas.dto.assigment;

import lombok.Builder;
import lombok.Data;

import java.time.OffsetDateTime;

@Data
@Builder
public class AssignmentResponse {

    private Long id;

    private Long tripId;
    private OffsetDateTime departureAt;

    private Long driverId;
    private String driverName;

    private Long dispatcherId;
    private String dispatcherName;

    private Boolean checklistOk;
    private OffsetDateTime assignedAt;
}
