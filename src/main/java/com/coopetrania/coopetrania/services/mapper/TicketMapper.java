package com.coopetrania.coopetrania.services.mapper;

import com.coopetrania.coopetrania.DTOs.RouteDTO;
import com.coopetrania.coopetrania.DTOs.TicketDTO;
import com.coopetrania.coopetrania.entities.*;
import com.coopetrania.coopetrania.utilities.PaymentMethod;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.data.rest.webmvc.config.RootResourceInformationHandlerMethodArgumentResolver;

@Mapper(componentModel = "spring")
public interface TicketMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "trip", source = "tripServ")
    @Mapping(target = "status", ignore = true)
    @Mapping(target = "passenger", source = "passengerServ")
    @Mapping(target = "seatHold", source = "seatHoldServ")
    @Mapping(target = "fromStop", source = "fromStopServ")
    @Mapping(target = "toStop", source = "toStopServ")
    @Mapping(target = "paymentMethod", source = "paymentMethodServ")
    @Mapping(target = "baggageList", ignore = true)
    Ticket toEntity(TicketDTO.TicketRequest request, Trip tripServ, User passengerServ, SeatHold seatHoldServ,
                    Stop fromStopServ, Stop toStopServ, PaymentMethod paymentMethodServ);

    @Mapping(target = "id", source = "ticket.id")
    @Mapping(target = "tripId", source = "ticket.trip.id")
    @Mapping(target = "nameTrip", source = "ticket.trip.route.name")
    @Mapping(target = "passengerId", source = "ticket.passenger.id")
    @Mapping(target = "passengerName", source = "ticket.passenger.name")
    @Mapping(target = "seatHoldId", source = "ticket.seatHold.id")
    @Mapping(target = "seatNumber", source = "ticket.seatHold.seat.number")
    @Mapping(target = "fromStopId", source = "ticket.fromStop.id")
    @Mapping(target = "fromStopName", source = "ticket.fromStop.name")
    @Mapping(target = "toStopId", source = "ticket.toStop.id")
    @Mapping(target = "toStopName", source = "ticket.toStop.name")
    @Mapping(target = "payMethod", source = "payMethodServ")
    @Mapping(target = "ticketStatus", source = "ticketStatusServ")
    TicketDTO.TicketResponse toResponse(Ticket ticket, String payMethodServ, String ticketStatusServ);
}
