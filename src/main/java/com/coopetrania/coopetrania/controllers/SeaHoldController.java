package com.coopetrania.coopetrania.controllers;

import com.coopetrania.coopetrania.DTOs.SeatHoldDTO;
import com.coopetrania.coopetrania.services.SeatHoldService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/seatHold")
@RequiredArgsConstructor
public class SeaHoldController {
    private final SeatHoldService seatHoldService;
    @GetMapping("/getSeatHoldsForSell")
    public ResponseEntity<List<SeatHoldDTO.SeatHoldResponse>> findSeatHoldsForSell(
            @RequestParam String origin,
            @RequestParam String destination,
            @RequestParam Long tripId) {

        List<SeatHoldDTO.SeatHoldResponse>  seatHoldResponses = seatHoldService.getByTrip(tripId, origin, destination);
        return ResponseEntity.ok(seatHoldResponses);
    }

    @PutMapping("/noShow")
    public ResponseEntity<List<SeatHoldDTO.SeatHoldResponse>> noShowSeatHold(@RequestBody List<SeatHoldDTO.SeatHoldResponse> seatHoldResponse) {

        List<SeatHoldDTO.SeatHoldResponse> updatedSeatHold = seatHoldService.noShowSeatHold(seatHoldResponse);
        return ResponseEntity.ok(updatedSeatHold);
    }
}
