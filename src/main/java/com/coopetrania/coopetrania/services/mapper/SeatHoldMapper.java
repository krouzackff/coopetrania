package com.coopetrania.coopetrania.services.mapper;

import com.coopetrania.coopetrania.DTOs.SeatHoldDTO;
import com.coopetrania.coopetrania.entities.SeatHold;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface SeatHoldMapper {

    @Mapping(target = "number", source = "seatHold.seat.number")
    @Mapping(target = "type", source = "type")
    @Mapping(target = "price", source = "price")
    @Mapping(target = "idOrigen", source = "idOrigen")
    @Mapping(target = "idDestination", source = "idDestination")
    @Mapping(target = "id", source = "seatHold.id")
    SeatHoldDTO.SeatHoldResponse toResponse(SeatHold seatHold, String type, Integer price, Long idOrigen, Long idDestination);
}
