package com.ProyectoReservas.controller;

import com.ProyectoReservas.dto.assigment.AssignmentCreateRequest;
import com.ProyectoReservas.dto.assigment.AssignmentResponse;
import com.ProyectoReservas.dto.assigment.AssignmentUpdateChecklistRequest;
import com.ProyectoReservas.service.interfaces.AssignmentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.OffsetDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/assignments")
@RequiredArgsConstructor
public class AssignmentController {

    private final AssignmentService assignmentService;

    // Crear assignment → Solo ADMIN o DISPATCHER
    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'DISPATCHER')")
    public AssignmentResponse create(@Valid @RequestBody AssignmentCreateRequest request) {
        return assignmentService.createAssignment(request);
    }

    // Marcar checklist → Solo ADMIN o DISPATCHER
    @PutMapping("/{id}/checklist")
    @PreAuthorize("hasAnyRole('ADMIN', 'DISPATCHER')")
    public AssignmentResponse updateChecklist(
            @PathVariable Long id,
            @Valid @RequestBody AssignmentUpdateChecklistRequest request
    ) {
        return assignmentService.updateChecklist(id, request);
    }

    // Obtener assignment → cualquier autenticado
    @GetMapping("/{id}")
    @PreAuthorize("isAuthenticated()")
    public AssignmentResponse getById(@PathVariable Long id) {
        return assignmentService.getById(id);
    }

    // Obtener assignments por trip → cualquier autenticado
    @GetMapping("/trip/{tripId}")
    @PreAuthorize("isAuthenticated()")
    public List<AssignmentResponse> getByTrip(@PathVariable Long tripId) {
        return assignmentService.getByTrip(tripId);
    }

    // Obtener assignments por driver y fecha
    // → DRIVER puede ver los suyos
    // → ADMIN o DISPATCHER pueden ver cualquiera
    @GetMapping("/driver/{driverId}")
    @PreAuthorize("hasAnyRole('DRIVER','ADMIN','DISPATCHER')")
    public List<AssignmentResponse> getByDriverAndDate(
            @PathVariable Long driverId,
            @RequestParam("date")
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) OffsetDateTime date
    ) {
        return assignmentService.getByDriverAndDate(driverId, date);
    }

    // Eliminar assignment → ADMIN o DISPATCHER
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','DISPATCHER')")
    public void delete(@PathVariable Long id) {
        assignmentService.delete(id);
    }
}
