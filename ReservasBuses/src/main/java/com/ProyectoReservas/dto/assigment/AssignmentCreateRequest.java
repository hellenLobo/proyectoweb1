package com.ProyectoReservas.dto.assigment;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class AssignmentCreateRequest {

    @NotNull(message = "tripId is required")
    private Long tripId;

    @NotNull(message = "driverId is required")
    private Long driverId;

    // Dispatcher es opcional
    private Long dispatcherId;
}
