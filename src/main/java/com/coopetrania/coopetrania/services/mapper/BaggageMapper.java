package com.coopetrania.coopetrania.services.mapper;

import com.coopetrania.coopetrania.DTOs.BaggageDTO;
import com.coopetrania.coopetrania.entities.Baggage;
import com.coopetrania.coopetrania.entities.Ticket;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface BaggageMapper {
    @Mapping(target = "id", ignore = true)
    Baggage toEntity(BaggageDTO.BaggageRequest request, Ticket ticketServ);

    BaggageDTO.BaggageResponse toResponse(Baggage baggage);
}
