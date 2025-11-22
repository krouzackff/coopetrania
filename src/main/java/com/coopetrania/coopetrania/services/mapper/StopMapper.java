package com.coopetrania.coopetrania.services.mapper;

import com.coopetrania.coopetrania.DTOs.StopDTO;
import com.coopetrania.coopetrania.entities.Route;
import com.coopetrania.coopetrania.entities.Stop;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface StopMapper {

    public StopDTO.StopResponse toResponse(Stop stop);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "route", source = "route")
    @Mapping(target = "fareRulesFrom", ignore = true)
    @Mapping(target = "fareRulesTo", ignore = true)
    @Mapping(target = "ticketsFrom", ignore = true)
    @Mapping(target = "ticketsTo", ignore = true)
    @Mapping(target = "parcelsFrom", ignore = true)
    @Mapping(target = "parcelsTo", ignore = true)
    @Mapping(target = "name", source = "createRequest.name")
    public Stop toEntity(StopDTO.StopCreateRequest createRequest, Route route);
}
