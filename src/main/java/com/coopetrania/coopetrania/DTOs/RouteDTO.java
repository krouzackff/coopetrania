package com.coopetrania.coopetrania.DTOs;



import java.io.Serializable;
import java.util.List;

public class RouteDTO {
    public record RouteRequest(String code, String name, String origin, String destination,
                                String distanceKm, String duration) implements Serializable {}

    public record RouteResponse(Long id, String code, String name, String origin, String destination,
                                String distanceKm, String duration, String stops) implements Serializable {}

    public record RouteWithStops (RouteDTO.RouteRequest route, List<StopDTO.StopCreateRequest> stops) implements Serializable {}
}
