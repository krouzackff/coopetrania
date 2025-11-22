package com.coopetrania.coopetrania.entities;

import com.coopetrania.coopetrania.utilities.BusStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "buses")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Bus {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "plate", nullable = false, length = 10, unique = true)
    private String plate;

    @Column(name = "capacity", nullable = false)
    private String capacity;

    @Column(name = "amenities")
    private String amenities;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private BusStatus status = BusStatus.WORKING;

    @OneToMany(mappedBy = "bus")
    private List<Trip> trips = new ArrayList<>();

    @OneToMany(mappedBy = "bus")
    private List<Seat> seats = new ArrayList<>();
}