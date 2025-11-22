package com.ProyectoReservas.dto.config;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ConfigResponse {
    private String key;
    private String value;
}

