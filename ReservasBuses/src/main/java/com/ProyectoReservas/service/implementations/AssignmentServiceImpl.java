package com.ProyectoReservas.service.implementations;

import com.ProyectoReservas.domain.entities.*;
import com.ProyectoReservas.domain.repositories.AssignmentRepository;
import com.ProyectoReservas.domain.repositories.TripRepository;
import com.ProyectoReservas.domain.repositories.UserRepository;
import com.ProyectoReservas.dto.assigment.AssignmentCreateRequest;
import com.ProyectoReservas.dto.assigment.AssignmentResponse;
import com.ProyectoReservas.dto.assigment.AssignmentUpdateChecklistRequest;
import com.ProyectoReservas.exception.ConflictException;
import com.ProyectoReservas.exception.ResourceNotFoundException;
import com.ProyectoReservas.mapper.AssignmentMapper;
import com.ProyectoReservas.service.interfaces.AssignmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AssignmentServiceImpl implements AssignmentService {

    private final AssignmentRepository assignmentRepository;
    private final TripRepository tripRepository;
    private final UserRepository userRepository;
    private final AssignmentMapper assignmentMapper;

    @Override
    public AssignmentResponse createAssignment(AssignmentCreateRequest req) {

        Trip trip = tripRepository.findById(req.getTripId())
                .orElseThrow(() -> new ResourceNotFoundException("Trip not found: " + req.getTripId()));

        boolean alreadyAssigned = !assignmentRepository.findByTripId(trip.getId()).isEmpty();
        if (alreadyAssigned) {
            throw new ConflictException("Trip already has an assignment");
        }

        User driver = userRepository.findById(req.getDriverId())
                .orElseThrow(() -> new ResourceNotFoundException("Driver not found: " + req.getDriverId()));

        if (driver.getRole() != Role.DRIVER) {
            throw new ConflictException("User is not a DRIVER");
        }

        if (driver.getStatus() != UserStatus.ACTIVE) {
            throw new ConflictException("Driver must be ACTIVE");
        }

        User dispatcher = null;

        if (req.getDispatcherId() != null) {
            dispatcher = userRepository.findById(req.getDispatcherId())
                    .orElseThrow(() -> new ResourceNotFoundException("Dispatcher not found: " + req.getDispatcherId()));

            if (dispatcher.getRole() != Role.DISPATCHER && dispatcher.getRole() != Role.ADMIN) {
                throw new ConflictException("User is not DISPATCHER or ADMIN");
            }

            if (dispatcher.getStatus() != UserStatus.ACTIVE) {
                throw new ConflictException("Dispatcher must be ACTIVE");
            }
        }

        Assignment assignment = Assignment.builder()
                .trip(trip)
                .driver(driver)
                .dispatcher(dispatcher)
                .checklistOk(false)
                .assignedAt(OffsetDateTime.now())
                .build();

        assignmentRepository.save(assignment);

        return assignmentMapper.toResponse(assignment);
    }

    @Override
    public AssignmentResponse updateChecklist(Long id, AssignmentUpdateChecklistRequest req) {

        Assignment assignment = assignmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Assignment not found: " + id));

        assignment.setChecklistOk(req.getChecklistOk());
        assignmentRepository.save(assignment);

        return assignmentMapper.toResponse(assignment);
    }

    @Override
    public AssignmentResponse getById(Long id) {

        Assignment assignment = assignmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Assignment not found: " + id));

        return assignmentMapper.toResponse(assignment);
    }

    @Override
    public List<AssignmentResponse> getByTrip(Long tripId) {

        return assignmentRepository.findByTripId(tripId)
                .stream()
                .map(assignmentMapper::toResponse)
                .toList();
    }

    @Override
    public List<AssignmentResponse> getByDriverAndDate(Long driverId, OffsetDateTime date) {

        return assignmentRepository.findByDriverAndDate(driverId, date)
                .stream()
                .map(assignmentMapper::toResponse)
                .toList();
    }

    @Override
    public void delete(Long id) {

        if (!assignmentRepository.existsById(id)) {
            throw new ResourceNotFoundException("Assignment not found: " + id);
        }

        assignmentRepository.deleteById(id);
    }
}
