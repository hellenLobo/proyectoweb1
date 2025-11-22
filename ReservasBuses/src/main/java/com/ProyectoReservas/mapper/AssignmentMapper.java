package com.ProyectoReservas.mapper;

import com.ProyectoReservas.domain.entities.Assignment;
import com.ProyectoReservas.dto.assigment.AssignmentResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface AssignmentMapper {

    @Mapping(target = "tripId", source = "trip.id")
    @Mapping(target = "departureAt", source = "trip.departureAt")

    @Mapping(target = "driverId", source = "driver.id")
    @Mapping(target = "driverName", source = "driver.name")

    @Mapping(target = "dispatcherId", source = "dispatcher.id")
    @Mapping(target = "dispatcherName", source = "dispatcher.name")
    AssignmentResponse toResponse(Assignment assignment);
}
