package com.coopetrania.coopetrania.services;

import com.coopetrania.coopetrania.DTOs.UserDTO;
import com.coopetrania.coopetrania.utilities.Role;

public interface AuthServiceInter {

    UserDTO.UserResponseAuth register(UserDTO.UserCreateRequestAuth request, String role);

    UserDTO.UserResponseAuth login(UserDTO.UserLoginRequest request);

    UserDTO.UserResponseAuth loginSystem(UserDTO.UserLoginRequest request);

    Role asignarRol(String role);

    String asignarRolString(Role role);
}