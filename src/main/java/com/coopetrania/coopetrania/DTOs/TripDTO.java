package com.coopetrania.coopetrania.DTOs;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public class TripDTO {
    public record TripCreateRequest(Long routeId, Long busId, LocalDate date, LocalTime departureAt, LocalTime arrivalEta) implements Serializable{}

    public record TripResponse(Long id, Long routeId, String routeName, Long busId,
                               String plate, LocalDate date, LocalTime departureAt, LocalTime arrivalEta,
                               String tripStatus, String stops, String origin, String destination
    ) implements Serializable{}
    public record TripRequest(LocalDate date, String origin, String destination){}
}
