package com.ProyectoReservas.dto.assigment;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class AssignmentUpdateChecklistRequest {

    @NotNull(message = "checklistOk is required")
    private Boolean checklistOk;
}

