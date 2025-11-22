package com.coopetrania.coopetrania.controllers;

import com.coopetrania.coopetrania.DTOs.FareRuleDTO;
import com.coopetrania.coopetrania.DTOs.RouteDTO;
import com.coopetrania.coopetrania.services.FareRuleServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/fare")
@RequiredArgsConstructor
public class FareRuleController {
    private final FareRuleServiceImpl fareRuleService;
    @PostMapping("/update")
    public ResponseEntity<FareRuleDTO.FareRuleResponse> update(@RequestBody FareRuleDTO.FareRuleUpdate update){
        try {
            return ResponseEntity.ok(fareRuleService.update(update));
        }catch (RuntimeException e){
            throw new RuntimeException(e);
        }
    }

    @PostMapping("/findByRoute")
    public ResponseEntity<List<FareRuleDTO.FareRuleResponse>> findByRoute(@RequestBody Long id){
        try {
            return ResponseEntity.ok(fareRuleService.findAllByRoute(id));
        }catch (RuntimeException e){
            throw new RuntimeException(e);
        }
    }
}
