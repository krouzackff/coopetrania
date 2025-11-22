package com.coopetrania.coopetrania.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "stops")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Stop {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", nullable = false, length = 100)
    private String name;

    @ManyToOne
    @JoinColumn(name = "route_id", nullable = false)
    private Route route;

    @Column(name = "stop_order", nullable = false)
    private Integer order;

    @Column(name = "latitude", nullable = false)
    private String lat;

    @Column(name = "longitude", nullable = false)
    private String lng;

    @OneToMany(mappedBy = "fromStop")
    List<FareRule> fareRulesFrom = new ArrayList<>();

    @OneToMany(mappedBy = "toStop")
    List<FareRule> fareRulesTo = new ArrayList<>();

    @OneToMany(mappedBy = "fromStop")
    List<FareRule> ticketsFrom = new ArrayList<>();

    @OneToMany(mappedBy = "toStop")
    List<FareRule> ticketsTo = new ArrayList<>();

    @OneToMany(mappedBy = "fromStop")
    List<FareRule> parcelsFrom = new ArrayList<>();

    @OneToMany(mappedBy = "toStop")
    List<FareRule> parcelsTo = new ArrayList<>();
}
