package com.coopetrania.coopetrania.services.mapper;


import com.coopetrania.coopetrania.DTOs.FareRuleDTO;
import com.coopetrania.coopetrania.entities.FareRule;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface FareRuleMapper {

    @Mapping(target = "id", source = "fareRule.id")
    @Mapping(target = "fromStopName", expression = "java(fareRule.getFromStop().getName())")
    @Mapping(target = "toStopName", expression = "java(fareRule.getToStop().getName())")
    FareRuleDTO.FareRuleResponse toResponse(FareRule fareRule);
}
