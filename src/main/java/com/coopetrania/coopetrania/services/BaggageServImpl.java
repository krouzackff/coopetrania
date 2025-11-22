package com.coopetrania.coopetrania.services;

import com.coopetrania.coopetrania.DTOs.BaggageDTO;
import com.coopetrania.coopetrania.entities.Baggage;
import com.coopetrania.coopetrania.entities.Ticket;
import com.coopetrania.coopetrania.repositories.BaggageRepository;
import com.coopetrania.coopetrania.repositories.TicketRepository;
import com.coopetrania.coopetrania.services.mapper.BaggageMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BaggageServImpl {
    private final BaggageMapper baggageMapper;
    private final BaggageRepository baggageRepository;
    private final TicketRepository ticketRepository;

    public BaggageDTO.BaggageResponse create(BaggageDTO.BaggageRequest request) {
        try {
            // Validaciones básicas
            if (request.ticketId() == null || request.ticketId() <= 0) {
                throw new RuntimeException("ID de ticket inválido");
            }

            if (request.weightKg() == null || request.weightKg() <= 0) {
                throw new RuntimeException("El peso debe ser mayor a 0");
            }

            if (request.tagCode() == null || request.tagCode().trim().isEmpty()) {
                throw new RuntimeException("El código de etiqueta es requerido");
            }

            Ticket ticket = ticketRepository.findById(request.ticketId())
                    .orElseThrow(() -> new RuntimeException("No se encontró el ticket con ID: " + request.ticketId()));

            Baggage baggage = baggageMapper.toEntity(request, ticket);
            Baggage savedBaggage = baggageRepository.save(baggage);

            return baggageMapper.toResponse(savedBaggage);

        } catch (Exception e) {
            // Log del error para debugging
            System.err.println("Error creando equipaje: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Error al crear equipaje: " + e.getMessage());
        }
    }

    public List<BaggageDTO.BaggageResponse> findAllByTicket(Long id) {
        try {
            if (id == null || id <= 0) {
                throw new RuntimeException("ID de ticket inválido");
            }
            return baggageRepository.findAllByTicketId(id)
                    .stream()
                    .map(baggageMapper::toResponse)
                    .toList();
        } catch (Exception e) {
            System.err.println("Error buscando equipajes: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Error al buscar equipajes: " + e.getMessage());
        }
    }
}