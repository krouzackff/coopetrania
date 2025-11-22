package com.coopetrania.coopetrania.entities;

import com.coopetrania.coopetrania.utilities.TripStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "trips")
public class Trip {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "route_id")
    private Route route;

    @ManyToOne
    @JoinColumn(name = "bus_id")
    private Bus bus;

    @Column(name = "trip_date", nullable = false)
    private LocalDate date;

    @Column(name = "departure_time", nullable = false)
    private LocalTime departureAt;

    @Column(name = "arrival_time", nullable = false)
    private LocalTime arrivalEta;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private TripStatus tripStatus = TripStatus.SCHEDULED;

    @OneToMany(mappedBy = "trip")
    private List<Ticket> tickets = new ArrayList<>();

    @OneToOne(mappedBy = "trip")
    private Assignment assignment;

    @OneToMany(mappedBy = "trip")
    private List<SeatHold> seatHolds = new ArrayList<>();

    public OffsetDateTime getDepartureDateTime() {
        return date.atTime(departureAt)
                .atOffset(OffsetDateTime.now().getOffset());
    }
}