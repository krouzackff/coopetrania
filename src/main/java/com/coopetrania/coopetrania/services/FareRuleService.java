package com.coopetrania.coopetrania.services;

import com.coopetrania.coopetrania.DTOs.FareRuleDTO;
import java.util.List;

public interface FareRuleService {
    FareRuleDTO.FareRuleResponse update(FareRuleDTO.FareRuleUpdate request);
    List<FareRuleDTO.FareRuleResponse> findAllByRoute(Long id);
}