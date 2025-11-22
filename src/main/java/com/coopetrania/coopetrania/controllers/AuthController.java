package com.coopetrania.coopetrania.controllers;

import com.coopetrania.coopetrania.DTOs.UserDTO;
import com.coopetrania.coopetrania.services.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<UserDTO.UserResponseAuth> register(@RequestBody UserDTO.UserCreateRequestAuth request) {
        try {
            UserDTO.UserResponseAuth response = authService.register(request, "PASSENGER");
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }
    }

    @PostMapping("/register/system")
    public ResponseEntity<UserDTO.UserResponseAuth> registerSystemUser(@RequestBody UserDTO.UserWithRol createRequest) {
        try {
            UserDTO.UserResponseAuth response = authService.register(createRequest.userCreateRequest(), createRequest.role());
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }
    }

    @PostMapping("/login")
    public ResponseEntity<UserDTO.UserResponseAuth> login(@RequestBody UserDTO.UserLoginRequest request) {
        UserDTO.UserResponseAuth response = authService.login(request);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/login/system")
    public ResponseEntity<UserDTO.UserResponseAuth> loginSystem(@RequestBody UserDTO.UserLoginRequest request) {
        UserDTO.UserResponseAuth response = authService.login(request);
        return ResponseEntity.ok(response);
    }
}