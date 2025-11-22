package com.coopetrania.coopetrania.controllers;

import com.coopetrania.coopetrania.DTOs.RouteDTO;
import com.coopetrania.coopetrania.services.RouteServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/route")
@RequiredArgsConstructor
public class RouteController {
    private final RouteServiceImpl routeService;

    @PostMapping("/create")
    public ResponseEntity<RouteDTO.RouteResponse> create(@RequestBody RouteDTO.RouteWithStops request){
        try {
            return ResponseEntity.ok(routeService.create(request.route(), request.stops()));
        }catch (RuntimeException e){
            throw new RuntimeException(e);
        }
    }
    @GetMapping("/getAll")
    public ResponseEntity<List<RouteDTO.RouteResponse>> getAll(){
        try {
            return ResponseEntity.ok(routeService.getAll());
        }catch (RuntimeException e){
            throw new RuntimeException(e);
        }
    }
}
