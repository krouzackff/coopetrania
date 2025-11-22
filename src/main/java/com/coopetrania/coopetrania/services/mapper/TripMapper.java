package com.coopetrania.coopetrania.services.mapper;

import com.coopetrania.coopetrania.DTOs.TripDTO;
import com.coopetrania.coopetrania.entities.Bus;
import com.coopetrania.coopetrania.entities.Route;
import com.coopetrania.coopetrania.entities.Stop;
import com.coopetrania.coopetrania.entities.Trip;
import com.coopetrania.coopetrania.utilities.TripStatus;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface TripMapper {

    @Mapping(target = "routeId", source = "route.id")
    @Mapping(target = "busId", source = "bus.id")
    @Mapping(target = "plate", source = "bus.plate")
    @Mapping(target = "routeName", source = "route.name")
    @Mapping(target = "stops", expression = "java(convertirAString(trip.getRoute().getStops()))")
    @Mapping(target = "origin", expression = "java(trip.getRoute().getOrigin())")
    @Mapping(target = "destination", expression = "java(trip.getRoute().getDestination())")
    TripDTO.TripResponse toResponse(Trip trip);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "route", source = "routeServ")
    @Mapping(target = "bus", source = "busServ")
    @Mapping(target = "tripStatus", ignore = true)
    @Mapping(target = "tickets", ignore = true)
    @Mapping(target = "assignment", ignore = true)
    @Mapping(target = "seatHolds", ignore = true)
    Trip toEntity(TripDTO.TripCreateRequest tripRequest, Route routeServ, Bus busServ);


//    default List<String> mapStops(List<Stop> stops) {
//        if (stops == null) return new ArrayList<>();
//        return stops.stream()
//                .sorted(Comparator.comparing(Stop::getOrder))
//                .map(Stop::getName)
//                .collect(Collectors.toList());
//    }

    default String convertirAString(List<Stop> stops){
        if (stops == null || stops.isEmpty()) {
            return "";
        }

        return stops.stream()
                .sorted(Comparator.comparingInt(Stop::getOrder))
                .map(stop -> stop.getOrder() + ". " + stop.getName())
                .collect(Collectors.joining(" "));
    }
}
