package com.coopetrania.coopetrania.controllers;

import com.coopetrania.coopetrania.DTOs.AssignmentDTO;
import com.coopetrania.coopetrania.DTOs.UserDTO;
import com.coopetrania.coopetrania.services.AssignmentServiceImpl;
import com.coopetrania.coopetrania.services.UserServiceImpl;
import com.coopetrania.coopetrania.utilities.Role;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("api/assignment")
@RequiredArgsConstructor
public class AssignmentController {
    private final AssignmentServiceImpl assignmentService;
    @PostMapping("/create")
    public ResponseEntity<AssignmentDTO.assignmentResponse> create(@RequestBody AssignmentDTO.assignmentRequest request){
        try {
            return ResponseEntity.ok(assignmentService.create(request));
        }catch (RuntimeException e){
            throw new RuntimeException(e);
        }
    }
    @GetMapping("/findByIdTrip/{id}")
    public ResponseEntity<AssignmentDTO.assignmentResponse> findByTripId(@PathVariable  Long id){
        try {
            return ResponseEntity.ok(assignmentService.getByIdTrip(id));
        }catch (RuntimeException e){
            throw new RuntimeException(e + "error en el controller de assignment");
        }
    }
}
