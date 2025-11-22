package com.ProyectoReservas.service.implementations;

import com.ProyectoReservas.domain.entities.Config;
import com.ProyectoReservas.domain.repositories.ConfigRepository;
import com.ProyectoReservas.dto.config.ConfigRequest;
import com.ProyectoReservas.dto.config.ConfigResponse;
import com.ProyectoReservas.dto.config.ConfigUpdateRequest;
import com.ProyectoReservas.exception.ConflictException;
import com.ProyectoReservas.exception.ResourceNotFoundException;
import com.ProyectoReservas.mapper.ConfigMapper;
import com.ProyectoReservas.service.interfaces.ConfigService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ConfigServiceImpl implements ConfigService {

    private final ConfigRepository configRepository;
    private final ConfigMapper configMapper;

    @Override
    public ConfigResponse create(ConfigRequest req) {

        if (configRepository.existsById(req.getKey())) {
            throw new ConflictException("Config with key " + req.getKey() + " already exists.");
        }

        Config cfg = Config.builder()
                .key(req.getKey())
                .value(req.getValue())
                .build();

        configRepository.save(cfg);

        return configMapper.toResponse(cfg);
    }

    @Override
    public ConfigResponse update(String key, ConfigUpdateRequest req) {

        Config cfg = configRepository.findById(key)
                .orElseThrow(() -> new ResourceNotFoundException("Config not found: " + key));

        cfg.setValue(req.getValue());
        configRepository.save(cfg);

        return configMapper.toResponse(cfg);
    }

    @Override
    public ConfigResponse get(String key) {

        Config cfg = configRepository.findById(key)
                .orElseThrow(() -> new ResourceNotFoundException("Config not found: " + key));

        return configMapper.toResponse(cfg);
    }

    @Override
    public void delete(String key) {

        if (!configRepository.existsById(key)) {
            throw new ResourceNotFoundException("Config not found: " + key);
        }

        configRepository.deleteById(key);
    }

    @Override
    public List<ConfigResponse> getAll() {

        return configRepository.findAll()
                .stream()
                .map(configMapper::toResponse)
                .toList();
    }
}

