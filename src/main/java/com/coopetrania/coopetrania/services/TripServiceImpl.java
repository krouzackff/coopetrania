package com.coopetrania.coopetrania.services;

import com.coopetrania.coopetrania.DTOs.TripDTO;
import com.coopetrania.coopetrania.entities.*;
import com.coopetrania.coopetrania.repositories.*;
import com.coopetrania.coopetrania.services.mapper.TripMapper;
import com.coopetrania.coopetrania.utilities.SeatHoldStatus;
import com.coopetrania.coopetrania.utilities.TripStatus;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Transactional
@RequiredArgsConstructor
@Service
public class TripServiceImpl {

    private final RouteRepository routeRepository;
    private final BusRepository busRepository;
    private final TripMapper tripMapper;
    private final TripRepository tripRepository;
    private final SeatRepository seatRepository;
    private final SeatHoldRepository seatHoldRepository;

    public TripDTO.TripResponse createTrip(TripDTO.TripCreateRequest request) {
        Bus bus = busRepository.findById(request.busId()).get();
        Integer seatCantity = seatRepository.countSeatsByBus(bus);
        if (seatCantity < 1){
            throw new RuntimeException("El bus en cuestion no tiene sillas registradas");
        }
        // 1 buscar dependencias
        Route route = routeRepository.findById(request.routeId()).get();
        // 2 mmapStruct hace la magia
        Trip trip = tripMapper.toEntity(request, route, bus);

            // 3 guardar
        Trip saved = tripRepository.save(trip);

        createSeatHoldsForTrip(saved, bus);

        // 4 MapStruct hace mas magia
        return tripMapper.toResponse(saved);
    }

    private void createSeatHoldsForTrip(Trip trip, Bus bus) {
        List<Seat> seats = seatRepository.findByBusId(bus.getId());

        for (Seat seat : seats) {
            SeatHold seatHold = new SeatHold();
            seatHold.setTrip(trip);
            seatHold.setSeat(seat);
            seatHold.setStatus(SeatHoldStatus.AVAILABLE);  // disponible para reservar
            seatHold.setExpiresAt(trip.getDepartureDateTime());  // sin expiracion hasta que alguien reserve

            seatHoldRepository.save(seatHold);
        }
    }

    public TripDTO.TripResponse getTrip(Long id) {
        Trip trip = tripRepository.findById(id)  // posible N+1, pero no importa
                .orElseThrow(() -> new RuntimeException("Trip no encontrado"));

        return tripMapper.toResponse(trip);  // mapStruct funciona igual
    }

    public List<TripDTO.TripResponse> getAll(){
        return tripRepository.findAll().stream().map(tripMapper::toResponse).toList();
    }

    public List<TripDTO.TripResponse> search(String origin, String destination, LocalDate date) {
        List<Route> routes = routeRepository.findByOriginAndDestination(origin, destination);
        List<Trip> trips = new ArrayList<>();

        for (Route route : routes) {
            List<Trip> tripsForRoute = tripRepository.findByRoute(route);
            for (Trip tripsRoute: tripsForRoute){
                if (tripsRoute.getDate().isEqual(date)){
                    trips.add(tripsRoute);
                }
            }
        }
        return trips.stream()
                .map(trip -> tripMapper.toResponse(trip))
                .collect(Collectors.toList());
    }
}
