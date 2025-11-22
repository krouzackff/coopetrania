package com.coopetrania.coopetrania.controllers;

import com.coopetrania.coopetrania.DTOs.BaggageDTO;
import com.coopetrania.coopetrania.services.BaggageServImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/baggage")
@RequiredArgsConstructor
public class BaggageController {

    private final BaggageServImpl baggageService;

    @PostMapping
    public ResponseEntity<?> createBaggage(@RequestBody BaggageDTO.BaggageRequest request) {
        try {
            BaggageDTO.BaggageResponse response = baggageService.create(request);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(
                    Map.of("error", e.getMessage(), "timestamp", LocalDateTime.now())
            );
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(
                    Map.of("error", "Error interno del servidor", "timestamp", LocalDateTime.now())
            );
        }
    }

    @GetMapping("/ticket/{ticketId}")
    public ResponseEntity<?> getBaggageByTicket(@PathVariable Long ticketId) {
        try {
            List<BaggageDTO.BaggageResponse> baggageList = baggageService.findAllByTicket(ticketId);
            return ResponseEntity.ok(baggageList);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(
                    Map.of("error", e.getMessage(), "timestamp", LocalDateTime.now())
            );
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(
                    Map.of("error", "Error interno del servidor", "timestamp", LocalDateTime.now())
            );
        }
    }
}