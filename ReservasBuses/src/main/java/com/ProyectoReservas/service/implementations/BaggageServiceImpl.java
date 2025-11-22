package com.ProyectoReservas.service.implementations;

import com.ProyectoReservas.domain.entities.Baggage;
import com.ProyectoReservas.domain.entities.Ticket;
import com.ProyectoReservas.domain.repositories.BaggageRepository;
import com.ProyectoReservas.domain.repositories.TicketRepository;
import com.ProyectoReservas.dto.baggage.BaggageCreateRequest;
import com.ProyectoReservas.dto.baggage.BaggageResponse;
import com.ProyectoReservas.dto.baggage.BaggageUpdateRequest;
import com.ProyectoReservas.exception.ConflictException;
import com.ProyectoReservas.exception.ResourceNotFoundException;
import com.ProyectoReservas.mapper.BaggageMapper;
import com.ProyectoReservas.service.interfaces.BaggageService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BaggageServiceImpl implements BaggageService {

    private final BaggageRepository baggageRepository;
    private final TicketRepository ticketRepository;
    private final BaggageMapper baggageMapper;

    @Override
    public BaggageResponse create(BaggageCreateRequest req) {

        Ticket ticket = ticketRepository.findById(req.getTicketId())
                .orElseThrow(() -> new ResourceNotFoundException("Ticket not found: " + req.getTicketId()));

        // Validar tagCode único
        if (req.getTagCode() != null) {
            boolean existsTag = baggageRepository.findAll()
                    .stream()
                    .anyMatch(b -> req.getTagCode().equals(b.getTagCode()));

            if (existsTag) {
                throw new ConflictException("tagCode already exists: " + req.getTagCode());
            }
        }

        Baggage baggage = Baggage.builder()
                .ticket(ticket)
                .weightKg(req.getWeightKg())
                .fee(req.getFee())
                .tagCode(req.getTagCode())
                .build();

        baggageRepository.save(baggage);

        return baggageMapper.toResponse(baggage);
    }

    @Override
    public BaggageResponse update(Long id, BaggageUpdateRequest req) {

        Baggage baggage = baggageRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Baggage not found: " + id));

        // Validar tagCode único si lo cambian
        if (req.getTagCode() != null) {
            boolean existsTag = baggageRepository.findAll()
                    .stream()
                    .anyMatch(b -> req.getTagCode().equals(b.getTagCode()) && !b.getId().equals(id));

            if (existsTag) {
                throw new ConflictException("tagCode already exists: " + req.getTagCode());
            }
        }

        if (req.getWeightKg() != null) baggage.setWeightKg(req.getWeightKg());
        if (req.getFee() != null) baggage.setFee(req.getFee());
        if (req.getTagCode() != null) baggage.setTagCode(req.getTagCode());

        baggageRepository.save(baggage);
        return baggageMapper.toResponse(baggage);
    }

    @Override
    public BaggageResponse get(Long id) {
        return baggageRepository.findById(id)
                .map(baggageMapper::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Baggage not found: " + id));
    }

    @Override
    public List<BaggageResponse> getByTicket(Long ticketId) {
        return baggageRepository.findByTicketId(ticketId)
                .stream()
                .map(baggageMapper::toResponse)
                .toList();
    }

    @Override
    public List<BaggageResponse> getByTrip(Long tripId) {

        return baggageRepository.findAll()
                .stream()
                .filter(b -> b.getTicket().getTrip().getId().equals(tripId))
                .map(baggageMapper::toResponse)
                .toList();
    }

    @Override
    public void delete(Long id) {
        if (!baggageRepository.existsById(id)) {
            throw new ResourceNotFoundException("Baggage not found: " + id);
        }
        baggageRepository.deleteById(id);
    }
}

