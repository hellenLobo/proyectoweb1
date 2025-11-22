package com.ProyectoReservas.mapper;

import com.ProyectoReservas.domain.entities.SeatHold;
import com.ProyectoReservas.dto.hold.SeatHoldResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface SeatHoldMapper {

    @Mapping(target = "tripId", source = "trip.id")
    @Mapping(target = "userId", source = "user.id")
    SeatHoldResponse toResponse(SeatHold seatHold);
}
