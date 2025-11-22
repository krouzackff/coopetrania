package com.coopetrania.coopetrania.services;

import com.coopetrania.coopetrania.DTOs.AssignmentDTO;

import java.util.List;

public interface AssignmentService {
    List<AssignmentDTO.assignmentResponse> findAll();
    AssignmentDTO.assignmentResponse create(AssignmentDTO.assignmentRequest request);
}
