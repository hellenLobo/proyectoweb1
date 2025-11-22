package com.ProyectoReservas.mapper;

import com.ProyectoReservas.domain.entities.Ticket;
import com.ProyectoReservas.dto.ticket.TicketResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface TicketMapper {

    @Mapping(target = "tripId", source = "trip.id")
    @Mapping(target = "passengerId", source = "passenger.id")
    @Mapping(target = "fromStopId", source = "fromStop.id")
    @Mapping(target = "toStopId", source = "toStop.id")
    TicketResponse toResponse(Ticket ticket);
}
