package com.ProyectoReservas.dto.report;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Data
@Builder
public class ParcelReportItem {

    private Long id;
    private String code;
    private Long tripId;
    private String routeCode;
    private String routeName;

    private String senderName;
    private String receiverName;

    private BigDecimal price;
    private String status;
    private OffsetDateTime createdAt;
}
