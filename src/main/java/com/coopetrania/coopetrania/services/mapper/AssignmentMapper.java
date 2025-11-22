package com.coopetrania.coopetrania.services.mapper;

import com.coopetrania.coopetrania.DTOs.AssignmentDTO;
import com.coopetrania.coopetrania.entities.Assignment;
import com.coopetrania.coopetrania.entities.Trip;
import com.coopetrania.coopetrania.entities.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface AssignmentMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "trip", source = "tripServ")
    @Mapping(target = "driver", source = "driverServ")
    @Mapping(target = "dispatcher", source = "dispatcherServ")
    @Mapping(target = "checklistOk", ignore = true)
    @Mapping(target = "assignedAt", ignore = true)
    public Assignment toEntity(AssignmentDTO.assignmentRequest request, Trip tripServ, User driverServ, User dispatcherServ);

    @Mapping(target = "tripId", source = "trip.id")
    @Mapping(target = "tripName", source = "trip.route.name")
    @Mapping(target = "driverId", source = "driver.id")
    @Mapping(target = "driverName", source = "driver.name")
    @Mapping(target = "dispatcherId", source = "dispatcher.id")
    @Mapping(target = "dispatcherName", source = "dispatcher.name")
    public AssignmentDTO.assignmentResponse toResponse(Assignment assignment);
}
