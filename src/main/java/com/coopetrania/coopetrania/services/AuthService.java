package com.coopetrania.coopetrania.services;

import com.coopetrania.coopetrania.DTOs.UserDTO;
import com.coopetrania.coopetrania.entities.User;
import com.coopetrania.coopetrania.repositories.UserRepository;
import com.coopetrania.coopetrania.services.mapper.UserMapper;
import com.coopetrania.coopetrania.utilities.Role;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserMapper userMapper;

    public UserDTO.UserResponseAuth register(UserDTO.UserCreateRequestAuth request, String role) {

        if (userRepository.existsByEmail(request.email())) {
            throw new RuntimeException("Email ya registrado: " + request.email());
        }


        User user = userMapper.toEntityAuth(request, asignarRol(role));
        user.setPassword(passwordEncoder.encode(request.password()));

        User savedUser = userRepository.save(user);


        return new UserDTO.UserResponseAuth(
                savedUser.getId(),
                "token-simulado-" + savedUser.getId(),
                asignarRolString(savedUser.getRole()),
                savedUser.getName()
        );
    }

    public UserDTO.UserResponseAuth login(UserDTO.UserLoginRequest request) {
        // 1. Buscar usuario
        User user = userRepository.findByEmail(request.email())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        // 2. Verificar contraseña
        if (!passwordEncoder.matches(request.password(), user.getPassword())) {
            throw new RuntimeException("Contraseña incorrecta");
        }

        // 3. Generar respuesta
        return new UserDTO.UserResponseAuth(
                user.getId(),
                "token-simulado-" + user.getId(),
                user.getRole().name(),
                user.getName()
        );
    }

    public UserDTO.UserResponseAuth loginSystem(UserDTO.UserLoginRequest request) {
        // 1. Buscar usuario
        User user = userRepository.findByEmail(request.email())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        if(user.getRole().equals(Role.PASSENGER)){
            throw new RuntimeException("Este usuario no tiene el permiso de acceder al sistema");
        }
        // 2. Verificar contraseña
        if (!passwordEncoder.matches(request.password(), user.getPassword())) {
            throw new RuntimeException("Contraseña incorrecta");
        }

        // 3. Generar respuesta
        return new UserDTO.UserResponseAuth(
                user.getId(),
                "token-simulado-" + user.getId(),
                user.getRole().name(),
                user.getName()
        );
    }

    public Role asignarRol(String role){
        return switch (role) {
            case "ADMIN" -> Role.ADMIN;
            case "CLERK" -> Role.CLERK;
            case "DRIVER" -> Role.DRIVER;
            case "DISPATCHER" -> Role.DISPATCHER;
            default -> Role.PASSENGER;
        };
    }

    public String asignarRolString(Role role){
        return switch (role) {
            case ADMIN -> "ADMIN";
            case CLERK -> "CLERK";
            case DRIVER -> "DRIVER";
            case DISPATCHER -> "DISPATCHER";
            default -> "PASSENGER";
        };
    }
}

