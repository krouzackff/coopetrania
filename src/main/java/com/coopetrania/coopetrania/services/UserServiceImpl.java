package com.coopetrania.coopetrania.services;

import com.coopetrania.coopetrania.DTOs.UserDTO;
import com.coopetrania.coopetrania.entities.User;
import com.coopetrania.coopetrania.repositories.UserRepository;
import com.coopetrania.coopetrania.services.mapper.UserMapper;
import com.coopetrania.coopetrania.utilities.Role;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Override
    public List<UserDTO.UserResponse> createUsers(List<UserDTO.UserCreateRequest> requests, Role role) {
        List<UserDTO.UserResponse> responses = new ArrayList<>();

        for (UserDTO.UserCreateRequest request : requests) {
            User user = userMapper.toEntity(request, role);
            User saved = userRepository.save(user);
            UserDTO.UserResponse response = userMapper.toResponse(saved, role.name());
            responses.add(response);
        }

        return responses;
    }

    @Override
    public List<UserDTO.UserResponse> findAllDrivers(){
        return userRepository.findAllByRole(Role.DRIVER).stream().map(user -> userMapper.toResponse(user, asignarRol(user.getRole())))
                .collect(Collectors.toList());
    }

    @Override
    public String asignarRol(Role role){
        return switch (role) {
            case ADMIN -> "ADMIN";
            case CLERK -> "CLERK";
            case DRIVER -> "DRIVER";
            case DISPATCHER -> "DISPATCHER";
            default -> "PASSENGER";
        };
    }


}
