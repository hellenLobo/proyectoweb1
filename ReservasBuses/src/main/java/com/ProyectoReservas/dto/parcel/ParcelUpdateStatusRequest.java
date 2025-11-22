package com.ProyectoReservas.dto.parcel;

import com.ProyectoReservas.domain.entities.ParcelStatus;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ParcelUpdateStatusRequest {

    @NotNull(message = "status is required")
    private ParcelStatus status;
}

