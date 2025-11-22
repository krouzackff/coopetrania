package com.coopetrania.coopetrania.services;

import com.coopetrania.coopetrania.DTOs.UserDTO;
import com.coopetrania.coopetrania.utilities.Role;

import java.util.List;

public interface UserService {
    List<UserDTO.UserResponse> createUsers(List<UserDTO.UserCreateRequest> requests, Role role);
    List<UserDTO.UserResponse> findAllDrivers();
    String asignarRol(Role role);
}
