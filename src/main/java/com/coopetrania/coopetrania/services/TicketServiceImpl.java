package com.coopetrania.coopetrania.services;

import com.coopetrania.coopetrania.DTOs.TicketDTO;
import com.coopetrania.coopetrania.entities.*;
import com.coopetrania.coopetrania.repositories.*;
import com.coopetrania.coopetrania.services.mapper.TicketMapper;
import com.coopetrania.coopetrania.services.mapper.UserMapper;
import com.coopetrania.coopetrania.utilities.PaymentMethod;
import com.coopetrania.coopetrania.utilities.SeatHoldStatus;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@RequiredArgsConstructor
@Service
public class TicketServiceImpl {
    private final TicketMapper ticketMapper;
    private final TicketRepository ticketRepository;
    private final TripRepository tripRepository;
    private final UserRepository userRepository;
    private final SeatHoldRepository seatHoldRepository;
    private final StopRepository stopRepository;
    private final UserMapper userMapper;

    @Transactional
    public List<TicketDTO.TicketResponse> create(List<TicketDTO.TicketRequest> requests) {
        List<TicketDTO.TicketRequest> processedRequests = new ArrayList<>();
        for (TicketDTO.TicketRequest request: requests){
            if(request.idUser() < 1L){
                User user = new User();
                user.setName(request.name());
                User saved = userRepository.save(user);
                TicketDTO.TicketRequest updateRequest = new TicketDTO.TicketRequest(
                        request.trip(),
                        request.name(),
                        saved.getId(),
                        request.seatHold(),
                        request.fromStop(),
                        request.toStop(),
                        request.price(),
                        request.payMethod()
                );
                processedRequests.add(updateRequest);
            }else{
                processedRequests.add(request);
            }
        }
        return processedRequests.stream()
                .map(request -> {

                    Trip trip = tripRepository.findById(request.trip()).orElseThrow(() -> new RuntimeException("no se encontro el trip"));
                    User user = userRepository.findById(request.idUser()).orElseThrow(() -> new RuntimeException("No se encontro el usuario en ticketservice  56"));
                    SeatHold seatHold = seatHoldRepository.findById(request.seatHold()).orElseThrow(() -> new RuntimeException("No se encontro el seatHold  57"));

                    seatHold.setStatus(SeatHoldStatus.SOLD);
                    seatHold.setUser(user);
                    seatHoldRepository.save(seatHold);

                    Stop fromStop = stopRepository.findById(request.fromStop()).orElseThrow(() -> new RuntimeException("No se encontro el fromstop 63"));
                    Stop toStop = stopRepository.findById(request.toStop()).orElseThrow(() -> new RuntimeException("No se encontro el toStop"));
                    PaymentMethod paymentMethod = asignadorMetodoDePago(request.payMethod());

                    Ticket ticket = ticketMapper.toEntity(request, trip, user, seatHold, fromStop, toStop, paymentMethod);
                    Ticket savedTicket = ticketRepository.save(ticket);

                    return ticketMapper.toResponse(savedTicket,request.payMethod(), "SOLD");
                })
                .toList();
    }

    public PaymentMethod asignadorMetodoDePago(String metodoPago){
        return switch (metodoPago) {
            case "TRANSFER" -> PaymentMethod.TRANSFER;
            case "QR" -> PaymentMethod.QR;
            case "CARD" -> PaymentMethod.CARD;
            default -> PaymentMethod.CASH;
        };
    }
}
