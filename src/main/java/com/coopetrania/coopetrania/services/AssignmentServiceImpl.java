package com.coopetrania.coopetrania.services;

import com.coopetrania.coopetrania.DTOs.AssignmentDTO;
import com.coopetrania.coopetrania.entities.Assignment;
import com.coopetrania.coopetrania.entities.Trip;
import com.coopetrania.coopetrania.entities.User;
import com.coopetrania.coopetrania.repositories.AssignmentRepository;
import com.coopetrania.coopetrania.repositories.TripRepository;
import com.coopetrania.coopetrania.repositories.UserRepository;
import com.coopetrania.coopetrania.services.mapper.AssignmentMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AssignmentServiceImpl {
    private final AssignmentRepository assignmentRepository;
    private final AssignmentMapper assignmentMapper;
    private final TripRepository tripRepository;
    private final UserRepository userRepository;


    public AssignmentDTO.assignmentResponse create(AssignmentDTO.assignmentRequest request){
        try {
            // Verificar si ya existe una asignación para este trip
            Optional<Assignment> asignacionExistente = assignmentRepository.findByTripId(request.tripId());

            if (asignacionExistente.isPresent()) {
                Assignment actAssignation = assignmentRepository.findByTripId(request.tripId()).orElseThrow(() -> new RuntimeException("No se encontro la asignacion activa"));
                User driver = userRepository.findById(request.driverId()).orElseThrow(() -> new RuntimeException("No se encontro al conductor al actualizar la asignacion"));
                actAssignation.setDriver(driver);
                assignmentRepository.save(actAssignation);
            }
        }catch (RuntimeException e){
            throw new RuntimeException(e);
        }
        User driver = userRepository.findById(request.driverId())
                .orElseThrow(() -> new RuntimeException("Conductor no encontrado con ID: " + request.driverId()));

        User dispatcher = userRepository.findById(request.dispatcherId())
                .orElseThrow(() -> new RuntimeException("Conductor no encontrado con ID: " + request.dispatcherId()));

        Trip trip = tripRepository.findById(request.tripId())
                .orElseThrow(() -> new RuntimeException("Trip not found ID: " + request.tripId()));

        Assignment assignment = assignmentMapper.toEntity(request, trip, driver, dispatcher);
        Assignment saved = assignmentRepository.save(assignment);
        return assignmentMapper.toResponse(saved);
    }

    public AssignmentDTO.assignmentResponse getById(Long id){
        Assignment assignment = assignmentRepository.findById(id).orElseThrow( () -> new RuntimeException("No existe el assignment"));
        return assignmentMapper.toResponse(assignment);
    }

    public List<AssignmentDTO.assignmentResponse> findAll(){
        return assignmentRepository.findAll().stream().map(assignmentMapper::toResponse).toList();
    }

    public AssignmentDTO.assignmentResponse getByIdTrip(long id){
        return assignmentMapper.toResponse(assignmentRepository.findByTripId(id).orElseThrow(() -> new RuntimeException("No se encontro el assignment con id: " +id)));
    }
    
}
