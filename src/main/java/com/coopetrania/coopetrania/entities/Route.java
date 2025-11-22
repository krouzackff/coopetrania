package com.coopetrania.coopetrania.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "route")
public class Route {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name")
    private String name;

    @Column(name = "code")
    private String code;

    @Column(name = "origin")
    private String origin;

    @Column(name = "destination")
    private String destination;

    @Column(name = "distanceKm", nullable = false, length = 6)
    private String distanceKm;

    @Column(name = "durationMin", nullable = false, length = 10)
    private String duration;

    @OneToMany(mappedBy = "route")
    private List<Trip> trips = new ArrayList<>();

    @OneToMany(mappedBy = "route")
    private List<FareRule> fareRules = new ArrayList<>();

    @OneToMany(mappedBy = "route", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<Stop> stops = new ArrayList<>();

}
