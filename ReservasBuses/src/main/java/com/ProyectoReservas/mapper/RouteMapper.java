package com.ProyectoReservas.mapper;

import com.ProyectoReservas.domain.entities.Route;
import com.ProyectoReservas.dto.route.RouteResponse;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface RouteMapper {

    RouteResponse toResponse(Route route);
}
