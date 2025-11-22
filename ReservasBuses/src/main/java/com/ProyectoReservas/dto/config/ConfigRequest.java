package com.ProyectoReservas.dto.config;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ConfigRequest {

    @NotBlank(message = "key is required")
    private String key;

    @NotBlank(message = "value is required")
    private String value;
}

