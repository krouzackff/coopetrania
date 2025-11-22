package com.coopetrania.coopetrania.controllers;

import com.coopetrania.coopetrania.DTOs.RouteDTO;
import com.coopetrania.coopetrania.DTOs.UserDTO;
import com.coopetrania.coopetrania.services.RouteServiceImpl;
import com.coopetrania.coopetrania.services.UserServiceImpl;
import com.coopetrania.coopetrania.utilities.Role;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/user")
@RequiredArgsConstructor
public class UserController {
    private final UserServiceImpl userService;

    @PostMapping("/create")
    public ResponseEntity<List<UserDTO.UserResponse>> create(@RequestBody List<UserDTO.UserCreateRequest> request){
        try {
            return ResponseEntity.ok(userService.createUsers(request, Role.PASSENGER));
        }catch (RuntimeException e){
            throw new RuntimeException(e);
        }
    }
    @GetMapping("/getAllDrivers")
    public ResponseEntity<List<UserDTO.UserResponse>> getAllDrivers(){
        try {
            return ResponseEntity.ok(userService.findAllDrivers());
        }catch (RuntimeException e){
            throw new RuntimeException(e);
        }
    }
}
