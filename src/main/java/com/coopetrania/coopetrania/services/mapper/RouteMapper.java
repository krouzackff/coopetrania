package com.coopetrania.coopetrania.services.mapper;

import com.coopetrania.coopetrania.DTOs.RouteDTO;
import com.coopetrania.coopetrania.entities.Route;
import com.coopetrania.coopetrania.entities.Stop;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface RouteMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "trips", ignore = true)
    @Mapping(target = "fareRules", ignore = true)
    @Mapping(target = "stops", ignore = true)
    Route toEntity(RouteDTO.RouteRequest request);

    @Mapping(target = "name", source = "route.name")
    @Mapping(target = "stops", expression = "java(convertirAString(route.getStops()))")
    RouteDTO.RouteResponse toResponse(Route route);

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
