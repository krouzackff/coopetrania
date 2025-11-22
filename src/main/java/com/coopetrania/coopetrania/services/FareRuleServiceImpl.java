package com.coopetrania.coopetrania.services;

import com.coopetrania.coopetrania.DTOs.FareRuleDTO;
import com.coopetrania.coopetrania.DTOs.RouteDTO;
import com.coopetrania.coopetrania.entities.FareRule;
import com.coopetrania.coopetrania.repositories.FareRuleRepository;
import com.coopetrania.coopetrania.services.mapper.FareRuleMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FareRuleServiceImpl {
    private final FareRuleRepository fareRuleRepository;
    private final FareRuleMapper fareRuleMapper;

    public FareRuleDTO.FareRuleResponse update(FareRuleDTO.FareRuleUpdate request){
        FareRule fareRule = fareRuleRepository.findById(request.id()).orElseThrow(() -> new RuntimeException("No se encontro el farerule"));
        fareRule.setBasePrice(request.basePrice());
        FareRule saved = fareRuleRepository.save(fareRule);
        return fareRuleMapper.toResponse(saved);
    }

    public List<FareRuleDTO.FareRuleResponse> findAllByRoute(Long id){

        try {
            return fareRuleRepository.findAllByRouteId(id).stream().map(fareRuleMapper::toResponse).toList();
        }catch (RuntimeException e){
            throw new RuntimeException(e);
        }
    }
}
