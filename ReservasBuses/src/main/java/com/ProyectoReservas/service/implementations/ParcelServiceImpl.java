package com.ProyectoReservas.service.implementations;

import com.ProyectoReservas.domain.entities.Parcel;
import com.ProyectoReservas.domain.entities.ParcelStatus;
import com.ProyectoReservas.domain.entities.Stop;
import com.ProyectoReservas.domain.entities.Trip;
import com.ProyectoReservas.domain.repositories.ParcelRepository;
import com.ProyectoReservas.domain.repositories.StopRepository;
import com.ProyectoReservas.domain.repositories.TripRepository;
import com.ProyectoReservas.dto.parcel.ParcelCreateRequest;
import com.ProyectoReservas.dto.parcel.ParcelResponse;
import com.ProyectoReservas.dto.parcel.ParcelUpdateStatusRequest;
import com.ProyectoReservas.exception.ConflictException;
import com.ProyectoReservas.exception.ResourceNotFoundException;
import com.ProyectoReservas.exception.UnprocessableEntityException;
import com.ProyectoReservas.mapper.ParcelMapper;
import com.ProyectoReservas.service.interfaces.ParcelService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ParcelServiceImpl implements ParcelService {

    private final TripRepository tripRepository;
    private final ParcelRepository parcelRepository;
    private final StopRepository stopRepository;
    private final ParcelMapper parcelMapper;

    @Override
    public ParcelResponse createParcel(Long tripId, ParcelCreateRequest req) {

        // 1. Validar Trip
        Trip trip = tripRepository.findById(tripId)
                .orElseThrow(() -> new ResourceNotFoundException("Trip not found: " + tripId));

        // 2. Validar from/to stops
        Stop fromStop = stopRepository.findById(req.getFromStopId())
                .orElseThrow(() -> new ResourceNotFoundException("fromStop not found"));

        Stop toStop = stopRepository.findById(req.getToStopId())
                .orElseThrow(() -> new ResourceNotFoundException("toStop not found"));

        if (!fromStop.getRoute().getId().equals(trip.getRoute().getId()) ||
                !toStop.getRoute().getId().equals(trip.getRoute().getId())) {
            throw new ConflictException("Stops do not belong to the same route as the trip");
        }

        if (fromStop.getPosition() >= toStop.getPosition()) {
            throw new ConflictException("Invalid segment for parcel");
        }

        // 3. Código único para la encomienda
        String code = "P-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();

        // 4. Crear Parcel
        Parcel parcel = Parcel.builder()
                .code(code)
                .trip(trip)
                .senderName(req.getSenderName())
                .senderPhone(req.getSenderPhone())
                .receiverName(req.getReceiverName())
                .receiverPhone(req.getReceiverPhone())
                .fromStop(fromStop)
                .toStop(toStop)
                .price(req.getPrice())  // si quieres cálculo automático, lo hacemos luego
                .status(ParcelStatus.CREATED)
                .createdAt(OffsetDateTime.now())
                .build();

        parcelRepository.save(parcel);

        return parcelMapper.toResponse(parcel);
    }

    @Override
    public ParcelResponse updateParcelStatus(Long parcelId, ParcelUpdateStatusRequest req) {

        Parcel parcel = parcelRepository.findById(parcelId)
                .orElseThrow(() -> new ResourceNotFoundException("Parcel not found: " + parcelId));

        ParcelStatus newStatus = req.getStatus();
        ParcelStatus current = parcel.getStatus();

        // reglas: CREATED → IN_TRANSIT → DELIVERED
        switch (current) {
            case CREATED -> {
                if (newStatus != ParcelStatus.IN_TRANSIT) {
                    throw new UnprocessableEntityException("CREATED can only change to IN_TRANSIT");
                }
            }
            case IN_TRANSIT -> {
                if (newStatus != ParcelStatus.DELIVERED && newStatus != ParcelStatus.FAILED) {
                    throw new UnprocessableEntityException("IN_TRANSIT can only change to DELIVERED or FAILED");
                }
            }
            case DELIVERED, FAILED -> {
                throw new UnprocessableEntityException("Delivered/Failed parcels cannot change status");
            }
        }

        parcel.setStatus(newStatus);
        parcelRepository.save(parcel);

        return parcelMapper.toResponse(parcel);
    }
}

