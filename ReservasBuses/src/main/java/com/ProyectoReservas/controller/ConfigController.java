package com.ProyectoReservas.controller;

import com.ProyectoReservas.dto.config.ConfigRequest;
import com.ProyectoReservas.dto.config.ConfigResponse;
import com.ProyectoReservas.dto.config.ConfigUpdateRequest;
import com.ProyectoReservas.service.interfaces.ConfigService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/configs")
@RequiredArgsConstructor
public class ConfigController {

    private final ConfigService configService;

    // Crear config → ADMIN
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ConfigResponse create(@Valid @RequestBody ConfigRequest request) {
        return configService.create(request);
    }

    // Editar config → ADMIN
    @PutMapping("/{key}")
    @PreAuthorize("hasRole('ADMIN')")
    public ConfigResponse update(
            @PathVariable String key,
            @Valid @RequestBody ConfigUpdateRequest request
    ) {
        return configService.update(key, request);
    }

    // Ver config → autenticado
    @GetMapping("/{key}")
    @PreAuthorize("isAuthenticated()")
    public ConfigResponse get(@PathVariable String key) {
        return configService.get(key);
    }

    // Ver todas las config → autenticado
    @GetMapping
    @PreAuthorize("isAuthenticated()")
    public List<ConfigResponse> getAll() {
        return configService.getAll();
    }

    // Eliminar → ADMIN
    @DeleteMapping("/{key}")
    @PreAuthorize("hasRole('ADMIN')")
    public void delete(@PathVariable String key) {
        configService.delete(key);
    }
}
