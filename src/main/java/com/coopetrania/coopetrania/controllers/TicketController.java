package com.coopetrania.coopetrania.controllers;

import com.coopetrania.coopetrania.DTOs.TicketDTO;
import com.coopetrania.coopetrania.repositories.TicketRepository;
import com.coopetrania.coopetrania.services.TicketServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ticket")
@RequiredArgsConstructor
public class TicketController {
    private final TicketServiceImpl ticketService;
    @PostMapping("/create")
    public ResponseEntity<List<TicketDTO.TicketResponse>> create(@RequestBody List<TicketDTO.TicketRequest> requests){
    try {
        return ResponseEntity.ok(ticketService.create(requests));
    }catch (RuntimeException e){
        throw new RuntimeException(e);
    }
    }
}
