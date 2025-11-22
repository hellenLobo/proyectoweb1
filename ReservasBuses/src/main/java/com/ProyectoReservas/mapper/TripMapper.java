package com.ProyectoReservas.mapper;

import com.ProyectoReservas.domain.entities.Trip;
import com.ProyectoReservas.dto.trip.TripResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface TripMapper {

    @Mapping(target = "routeId", source = "route.id")
    @Mapping(target = "busId", source = "bus.id")
    TripResponse toResponse(Trip trip);
}
