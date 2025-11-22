package com.ProyectoReservas.controller;

import com.ProyectoReservas.dto.parcel.ParcelCreateRequest;
import com.ProyectoReservas.dto.parcel.ParcelResponse;
import com.ProyectoReservas.dto.parcel.ParcelUpdateStatusRequest;
import com.ProyectoReservas.service.interfaces.ParcelService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class ParcelController {

    private final ParcelService parcelService;

    // Crear encomienda → CLERK, ADMIN
    @PostMapping("/trips/{tripId}/parcels")
    @PreAuthorize("hasAnyRole('CLERK','ADMIN')")
    public ParcelResponse create(
            @PathVariable Long tripId,
            @Valid @RequestBody ParcelCreateRequest request
    ) {
        return parcelService.createParcel(tripId, request);
    }

    // Cambiar estado → CLERK, ADMIN
    @PostMapping("/parcels/{parcelId}/status")
    @PreAuthorize("hasAnyRole('CLERK','ADMIN')")
    public ParcelResponse updateStatus(
            @PathVariable Long parcelId,
            @Valid @RequestBody ParcelUpdateStatusRequest request
    ) {
        return parcelService.updateParcelStatus(parcelId, request);
    }
}
