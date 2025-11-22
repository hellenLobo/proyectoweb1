package com.ProyectoReservas.service.interfaces;


import com.ProyectoReservas.dto.assigment.AssignmentCreateRequest;
import com.ProyectoReservas.dto.assigment.AssignmentResponse;
import com.ProyectoReservas.dto.assigment.AssignmentUpdateChecklistRequest;

import java.time.OffsetDateTime;
import java.util.List;

public interface AssignmentService {

    AssignmentResponse createAssignment(AssignmentCreateRequest request);

    AssignmentResponse updateChecklist(Long id, AssignmentUpdateChecklistRequest request);

    AssignmentResponse getById(Long id);

    List<AssignmentResponse> getByTrip(Long tripId);

    List<AssignmentResponse> getByDriverAndDate(Long driverId, OffsetDateTime date);

    void delete(Long id);
}
