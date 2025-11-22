package com.ProyectoReservas.service.implementations;

import com.ProyectoReservas.domain.entities.*;
import com.ProyectoReservas.domain.repositories.*;
import com.ProyectoReservas.dto.incident.IncidentCreateRequest;
import com.ProyectoReservas.dto.incident.IncidentResponse;
import com.ProyectoReservas.exception.ResourceNotFoundException;
import com.ProyectoReservas.mapper.IncidentMapper;
import com.ProyectoReservas.service.interfaces.IncidentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class IncidentServiceImpl implements IncidentService {

    private final IncidentRepository incidentRepository;
    private final TripRepository tripRepository;
    private final ParcelRepository parcelRepository;
    private final TicketRepository ticketRepository;
    private final IncidentMapper incidentMapper;

    @Override
    public IncidentResponse createIncident(IncidentCreateRequest req) {

        // Validacion segun el tipo de entidad
        switch (req.getEntityType()) {
            case TRIP -> tripRepository.findById(req.getEntityId())
                    .orElseThrow(() -> new ResourceNotFoundException("Trip not found: " + req.getEntityId()));

            case PARCEL -> parcelRepository.findById(req.getEntityId())
                    .orElseThrow(() -> new ResourceNotFoundException("Parcel not found: " + req.getEntityId()));

            case TICKET -> ticketRepository.findById(req.getEntityId())
                    .orElseThrow(() -> new ResourceNotFoundException("Ticket not found: " + req.getEntityId()));
        }

        // Construir entidad
        Incident incident = Incident.builder()
                .entityType(req.getEntityType())
                .entityId(req.getEntityId())
                .type(req.getType())
                .note(req.getNote())
                .createdAt(OffsetDateTime.now())
                .build();

        incidentRepository.save(incident);

        return incidentMapper.toResponse(incident);
    }

    @Override
    public List<IncidentResponse> listByType(IncidentType type) {
        return incidentRepository.findByType(type)
                .stream()
                .map(incidentMapper::toResponse)
                .toList();
    }

    @Override
    public List<IncidentResponse> searchByTypeAndDate(IncidentType type, OffsetDateTime start, OffsetDateTime end) {
        return incidentRepository.findByTypeAndDateRange(type, start, end)
                .stream()
                .map(incidentMapper::toResponse)
                .toList();
    }
}

