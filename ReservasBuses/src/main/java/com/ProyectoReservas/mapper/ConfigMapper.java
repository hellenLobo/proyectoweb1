package com.ProyectoReservas.mapper;

import com.ProyectoReservas.domain.entities.Config;
import com.ProyectoReservas.dto.config.ConfigResponse;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ConfigMapper {

    ConfigResponse toResponse(Config config);
}

