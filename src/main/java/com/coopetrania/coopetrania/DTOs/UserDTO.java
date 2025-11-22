package com.coopetrania.coopetrania.DTOs;

import java.io.Serializable;

public class UserDTO {
    public record UserCreateRequestAuth(String name, String email, String phone, String password) implements Serializable {}
    public record UserCreateRequest(String name, String email, String phone) implements Serializable {}
    public record UserResponse(Long id, String name, String email, String phone, String role, String status) implements  Serializable{}
    public record UserResponseAuth(Long id, String token, String role, String name) implements Serializable {}
    public record UserLoginRequest(String email, String password) implements Serializable{}
    public record UserWithRol(UserDTO.UserCreateRequestAuth userCreateRequest, String role) implements Serializable{}
}
