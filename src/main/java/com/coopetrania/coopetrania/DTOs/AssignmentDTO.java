package com.coopetrania.coopetrania.DTOs;

import java.io.Serializable;
import java.time.OffsetDateTime;

public class AssignmentDTO {
    public record assignmentRequest(Long tripId, Long driverId, Long dispatcherId) implements Serializable{}
    public record assignmentResponse(Long id, Long tripId, String tripName, Long driverId, String driverName, Long dispatcherId, String dispatcherName, Boolean checklistOk, OffsetDateTime assignedAt) implements Serializable{}
}
