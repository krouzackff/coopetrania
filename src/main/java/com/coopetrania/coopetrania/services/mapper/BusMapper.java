package com.coopetrania.coopetrania.services.mapper;

import com.coopetrania.coopetrania.DTOs.BusDTO;
import com.coopetrania.coopetrania.entities.Bus;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface BusMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "trips", ignore = true)
    @Mapping(target = "seats", ignore = true)
    @Mapping(target = "status", ignore = true)
    public Bus toEntity(BusDTO.BusCreateRequest createRequest);

    public BusDTO.BusResponse toResponse(Bus bus);
}
