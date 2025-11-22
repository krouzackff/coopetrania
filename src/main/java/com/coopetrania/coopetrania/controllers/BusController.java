package com.coopetrania.coopetrania.controllers;

import com.coopetrania.coopetrania.DTOs.BusDTO;
import com.coopetrania.coopetrania.DTOs.StopDTO;
import com.coopetrania.coopetrania.DTOs.UserDTO;
import com.coopetrania.coopetrania.services.BusServiceImp;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bus")
@RequiredArgsConstructor
public class BusController {
    private final BusServiceImp busServiceImp;
    @PostMapping("/create")
    public ResponseEntity<BusDTO.BusResponse> createBus(@RequestBody BusDTO.BusCreateRequest request){
        try {
            return ResponseEntity.ok(busServiceImp.createBus(request));
        }catch (RuntimeException e){
            throw new RuntimeException(e);
        }

    }
    @GetMapping("/getAll")
    public ResponseEntity<List<BusDTO.BusResponse>> getAll(){
        try {
            return ResponseEntity.ok(busServiceImp.findAll());
        }catch (RuntimeException e){
            throw new RuntimeException(e);
        }

    }
    @GetMapping("/test")
    public String test() {
        return "✅ Backend funcionando - " + new java.util.Date();
    }
}
