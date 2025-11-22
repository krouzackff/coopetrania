package com.coopetrania.coopetrania.services.mapper;

import com.coopetrania.coopetrania.DTOs.SeatDTO;
import com.coopetrania.coopetrania.entities.Bus;
import com.coopetrania.coopetrania.entities.Seat;
import com.coopetrania.coopetrania.utilities.Type;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface SeatMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "seatHolds", ignore = true)
    @Mapping(target = "type", source = "typeServ")
    @Mapping(target = "bus", source = "busServ")
    public Seat toEntity(SeatDTO.SeatCreateRequest createRequest, Type typeServ, Bus busServ);

    @Mapping(target = "busPlate", expression = "java(seat.getBus().getPlate())")
    @Mapping(target = "type", source = "typeServ")
    @Mapping(target = "bus", expression = "java(seat.getBus().getId())")
    public SeatDTO.SeatResponse toResponse(Seat seat, String typeServ);
}