package com.coopetrania.coopetrania.controllers;

import com.coopetrania.coopetrania.DTOs.StopDTO;
import com.coopetrania.coopetrania.services.StopServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/stops")
@RequiredArgsConstructor
public class StopController {
    private final StopServiceImpl stopService;

    @GetMapping("/request/distinct")
    public ResponseEntity<List<StopDTO.StopResponse>> getAllDistincts(){
        try {
            return ResponseEntity.ok(stopService.getAllDiferents());
        }catch (RuntimeException e){
            throw new RuntimeException(e);
        }
    }


}
