package com.ProyectoReservas.service.interfaces;

import com.ProyectoReservas.dto.config.ConfigRequest;
import com.ProyectoReservas.dto.config.ConfigResponse;
import com.ProyectoReservas.dto.config.ConfigUpdateRequest;

import java.util.List;

public interface ConfigService {

    ConfigResponse create(ConfigRequest request);

    ConfigResponse update(String key, ConfigUpdateRequest request);

    ConfigResponse get(String key);

    void delete(String key);

    List<ConfigResponse> getAll();
}

