package com.ProyectoReservas.dto.parcel;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.math.BigDecimal;

@Data
public class ParcelCreateRequest {

    @NotBlank(message = "senderName is required")
    private String senderName;

    private String senderPhone;

    @NotBlank(message = "receiverName is required")
    private String receiverName;

    private String receiverPhone;

    @NotNull(message = "fromStopId is required")
    private Long fromStopId;

    @NotNull(message = "toStopId is required")
    private Long toStopId;

    @NotNull(message = "price is required")
    private BigDecimal price; // Si prefieres que sea calculado, me avisas.
}

