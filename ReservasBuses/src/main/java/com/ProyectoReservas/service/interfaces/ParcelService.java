package com.ProyectoReservas.service.interfaces;

import com.ProyectoReservas.dto.parcel.ParcelCreateRequest;
import com.ProyectoReservas.dto.parcel.ParcelResponse;
import com.ProyectoReservas.dto.parcel.ParcelUpdateStatusRequest;

public interface ParcelService {

    ParcelResponse createParcel(Long tripId, ParcelCreateRequest request);

    ParcelResponse updateParcelStatus(Long parcelId, ParcelUpdateStatusRequest request);
}

