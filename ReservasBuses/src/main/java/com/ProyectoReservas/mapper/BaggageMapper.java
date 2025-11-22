package com.ProyectoReservas.mapper;

import com.ProyectoReservas.domain.entities.Baggage;
import com.ProyectoReservas.dto.baggage.BaggageResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface BaggageMapper {

    @Mapping(target = "ticketId", source = "ticket.id")
    @Mapping(target = "tripId", source = "ticket.trip.id")
    BaggageResponse toResponse(Baggage baggage);
}
