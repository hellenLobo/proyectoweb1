package com.ProyectoReservas.mapper;

import com.ProyectoReservas.domain.entities.Stop;
import com.ProyectoReservas.dto.route.StopResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface StopMapper {

    @Mapping(target = "routeId", source = "route.id")
    StopResponse toResponse(Stop stop);
}
