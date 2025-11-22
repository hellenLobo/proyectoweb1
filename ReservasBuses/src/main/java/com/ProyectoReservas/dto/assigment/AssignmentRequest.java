package com.ProyectoReservas.dto.assigment;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class AssignmentRequest {

    @NotNull(message = "driverId is required")
    private Long driverId;

    @NotNull(message = "dispatcherId is required")
    private Long dispatcherId;

    @NotNull(message = "checklistOk is required")
    private Boolean checklistOk;
}

