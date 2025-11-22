package com.coopetrania.coopetrania.DTOs;

import com.coopetrania.coopetrania.utilities.PaymentMethod;
import com.coopetrania.coopetrania.utilities.TicketStatus;

import java.io.Serializable;

public class TicketDTO {
    public record TicketRequest(Long trip, String name, Long idUser, Long seatHold,
                                Long fromStop, Long toStop, Double price,
                                String payMethod) implements Serializable{}


    public record TicketResponse(Long id, Long tripId, String nameTrip, Long passengerId,
                                String passengerName, Long seatHoldId, String seatNumber, Long fromStopId, String fromStopName,
                                Long toStopId, String toStopName, Double Price,
                                String payMethod, String ticketStatus) implements Serializable{}
}
