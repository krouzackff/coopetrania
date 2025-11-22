package com.coopetrania.coopetrania.entities;

import com.coopetrania.coopetrania.utilities.Role;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", nullable = false, length = 30)
    private String name;

    @Column(name = "email", nullable = false, length = 30, unique = true)
    private String email;

    @Column(name = "phone",nullable = false, length = 10, unique = true)
    private String phone;

    @Enumerated(EnumType.STRING)
    @Column(name = "role", nullable = false)
    private Role role;

    @Column(name = "status", nullable = false)
    private String status;

    @Column(name = "password_hash", nullable = false, length = 80)
    private String password;

    @Column(name = "created_At", nullable = false)
    private OffsetDateTime createdAt = OffsetDateTime.now();

    @OneToMany(mappedBy = "user")
    private List<SeatHold> seatHolds = new ArrayList<>();

    @OneToMany(mappedBy = "passenger")
    private List<Ticket> tickets = new ArrayList<>();

    @OneToMany(mappedBy = "driver")
    private List<Assignment> assignmentsDrivers = new ArrayList<>();

    @OneToMany(mappedBy = "dispatcher")
    private List<Assignment> assignmentsDispatchers = new ArrayList<>();


//    public void setPassword(String plainPassword) {
//
//        if (plainPassword == null || plainPassword.length() < 6) {
//            throw new IllegalArgumentException("Password muy corto");
//        }
//        this.password = PasswordUtil.
//                hashPassword(plainPassword);
//    }
//
//    public boolean verifyPassword(String plainPassword) {
//        return PasswordUtil.verifyPassword(plainPassword, this.password);
//    }

    public void setPasswordHash(String hashedPassword) {
        this.password = hashedPassword;
    }
}
