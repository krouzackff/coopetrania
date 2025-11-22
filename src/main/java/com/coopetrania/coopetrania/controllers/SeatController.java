package com.coopetrania.coopetrania.controllers;

import com.coopetrania.coopetrania.DTOs.SeatDTO;
import com.coopetrania.coopetrania.services.SeatServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("api/seat")
@RequiredArgsConstructor
public class SeatController {
    private final SeatServiceImpl seatService;

    @PostMapping("/create")
    public ResponseEntity<List<SeatDTO.SeatResponse>> createSeats(@RequestBody List<SeatDTO.SeatCreateRequest> requests){
        try {
            return ResponseEntity.ok(seatService.createSeats(requests));

        }catch (RuntimeException e){
            throw new RuntimeException(e);
        }
    }
}
