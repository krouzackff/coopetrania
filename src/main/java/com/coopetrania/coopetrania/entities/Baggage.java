package com.coopetrania.coopetrania.entities;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "baggages")
public class Baggage {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "ticket_id", nullable = false)
    private Ticket ticket;

    @Column(name = "weight_kg", nullable = false)
    private Double weightKg;

    @Column(name = "fee", nullable = false)
    private Double fee;

    @Column(name = "tag_code", nullable = false, length = 20, unique = true)
    private String tagCode;
}