package com.ProyectoReservas.dto.parcel;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Data
@Builder
public class ParcelResponse {

    private Long id;
    private String code;

    private Long tripId;
    private String senderName;
    private String receiverName;

    private String senderPhone;
    private String receiverPhone;

    private Long fromStopId;
    private Long toStopId;

    private BigDecimal price;

    private String status;
    private OffsetDateTime createdAt;
}

