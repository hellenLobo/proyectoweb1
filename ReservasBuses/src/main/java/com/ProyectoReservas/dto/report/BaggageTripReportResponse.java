package com.ProyectoReservas.dto.report;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class BaggageTripReportResponse {

    private Long tripId;
    private long baggageCount;
    private BigDecimal totalWeightKg;
    private BigDecimal totalFees;
}
