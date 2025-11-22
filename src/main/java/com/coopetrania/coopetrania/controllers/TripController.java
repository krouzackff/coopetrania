package com.coopetrania.coopetrania.controllers;

import com.coopetrania.coopetrania.DTOs.BusDTO;
import com.coopetrania.coopetrania.DTOs.TripDTO;
import com.coopetrania.coopetrania.services.BusServiceImp;
import com.coopetrania.coopetrania.services.TripServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/trip")
@RequiredArgsConstructor
public class TripController {
    private final TripServiceImpl tripServiceImp;
    @PostMapping("/create")
    public ResponseEntity<TripDTO.TripResponse> createBus(@RequestBody TripDTO.TripCreateRequest request){
        try {
            return ResponseEntity.ok(tripServiceImp.createTrip(request));
        }catch (RuntimeException e){
            throw new RuntimeException(e);
        }

    }
    @GetMapping("/getAll")
    public ResponseEntity<List<TripDTO.TripResponse>> getAll(){
        try {
            return ResponseEntity.ok(tripServiceImp.getAll());
        }catch (RuntimeException e){
            throw new RuntimeException(e);
        }
    }

    @GetMapping("/search")
    public ResponseEntity<List<TripDTO.TripResponse>> searchTrips(
            @RequestParam String origin,
            @RequestParam String destination,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {

        List<TripDTO.TripResponse> trips = tripServiceImp.search(origin, destination, date);
        return ResponseEntity.ok(trips);
    }
}
