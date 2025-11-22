package com.ProyectoReservas.mapper;

import com.ProyectoReservas.domain.entities.Parcel;
import com.ProyectoReservas.dto.parcel.ParcelResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ParcelMapper {

    @Mapping(target = "tripId", source = "trip.id")
    @Mapping(target = "fromStopId", source = "fromStop.id")
    @Mapping(target = "toStopId", source = "toStop.id")
    ParcelResponse toResponse(Parcel parcel);
}
