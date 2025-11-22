package com.coopetrania.coopetrania.services.mapper;

import com.coopetrania.coopetrania.DTOs.UserDTO;
import com.coopetrania.coopetrania.entities.User;
import com.coopetrania.coopetrania.utilities.Role;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserMapper {

    @Mapping(target = "role", source = "roleServ")
    UserDTO.UserResponse toResponse(User user, String roleServ);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "status", constant = "ACTIVE")
    @Mapping(target = "role", source = "roleServ")
    @Mapping(target = "seatHolds" , ignore = true)
    @Mapping(target = "tickets" , ignore = true)
    @Mapping(target = "assignmentsDrivers" , ignore = true)
    @Mapping(target = "assignmentsDispatchers" , ignore = true)
    @Mapping(target = "createdAt", expression = "java(java.time.OffsetDateTime.now())")
    @Mapping(target = "password", ignore = true)
    User toEntity(UserDTO.UserCreateRequest request, Role roleServ);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "status", constant = "ACTIVE")
    @Mapping(target = "role", source = "roleServ")
    @Mapping(target = "seatHolds" , ignore = true)
    @Mapping(target = "tickets" , ignore = true)
    @Mapping(target = "assignmentsDrivers" , ignore = true)
    @Mapping(target = "assignmentsDispatchers" , ignore = true)
    @Mapping(target = "createdAt", expression = "java(java.time.OffsetDateTime.now())")
    User toEntityAuth(UserDTO.UserCreateRequestAuth request, Role roleServ);

    User toEntityLogin(UserDTO.UserLoginRequest loginRequest);
}
