package com.coopetrania.coopetrania.services;

import com.coopetrania.coopetrania.DTOs.SeatHoldDTO;
import com.coopetrania.coopetrania.entities.*;
import com.coopetrania.coopetrania.repositories.FareRuleRepository;
import com.coopetrania.coopetrania.repositories.SeatHoldRepository;
import com.coopetrania.coopetrania.repositories.TripRepository;
import com.coopetrania.coopetrania.services.mapper.SeatHoldMapper;
import com.coopetrania.coopetrania.utilities.SeatHoldStatus;
import com.coopetrania.coopetrania.utilities.Type;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class SeatHoldService {
    private final SeatHoldRepository seatHoldRepository;
    private final TripRepository tripRepository;
    private final SeatHoldMapper seatHoldMapper;
    private final FareRuleRepository fareRuleRepository;

    public List<SeatHoldDTO.SeatHoldResponse> getByTrip(Long id, String stopOrigin, String stopDestination) {
        // 1. Obtener el trip
        Trip trip = tripRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Error al conseguir el trip en seathold service"));

        // 2. Obtener la ruta y stops
        Route route = trip.getRoute();
        List<Stop> stops = route.getStops();

        // 3. Encontrar los IDs de los stops
        Long idOrigen = hallarIdStop(stops, stopOrigin);
        Long idDestination = hallarIdStop(stops, stopDestination);

        if (idOrigen == 0L || idDestination == 0L) {
            throw new RuntimeException("No se encontraron los stops especificados");
        }

        // 4. Obtener la regla de tarifa
        FareRule fareRule = fareRuleRepository.getBetween(idOrigen, idDestination)
                .orElseThrow(() -> new RuntimeException("No se encontró regla de tarifa para la ruta especificada"));

        // 5. Obtener los SeatHolds del trip
        List<SeatHold> seatHolds = seatHoldRepository.findAvailableByTrip(trip);

        // 6. Calcular precio y mapear a DTO
        return seatHolds.stream()
                .map(seatHold -> {
                    int basePrice = fareRule.getBasePrice().intValue();
                    String seatType = typeToString(seatHold.getSeat().getType());
                    int finalPrice = calculatePrice(basePrice, seatType);

                    return seatHoldMapper.toResponse(seatHold, seatType, finalPrice, idOrigen, idDestination);
                })
                .collect(Collectors.toList());
    }

    private Long hallarIdStop(List<Stop> stops, String stopName) {
        for (Stop stop : stops) {
            if (stop.getName().equals(stopName)) {
                return stop.getId();
            }
        }
        return 0L;
    }

    private int calculatePrice(int basePrice, String seatType) {
        if ("PREFERENTIAL".equalsIgnoreCase(seatType)) {
            return (int) Math.round(basePrice * 1.20); // 20% más
        }
        return basePrice;
    }

    private String typeToString(Type type){
        if (type.equals(Type.PREFERENTIAL)){
            return "PREFERENTIAL";
        }
        return "STANDARD";
    }

    public List<SeatHoldDTO.SeatHoldResponse> noShowSeatHold(List<SeatHoldDTO.SeatHoldResponse> request) {
        List<SeatHoldDTO.SeatHoldResponse> updatedSeatHolds = new ArrayList<>();

        for (SeatHoldDTO.SeatHoldResponse seatHoldResponse : request) {

            SeatHold seatHold = seatHoldRepository.findById(seatHoldResponse.id())
                    .orElseThrow(() -> new RuntimeException("SeatHold no encontrado con ID: " + seatHoldResponse.id()));


            OffsetDateTime newExpiresAt = OffsetDateTime.now().plusMinutes(10);
            seatHold.setExpiresAt(newExpiresAt);


            seatHold.setStatus(SeatHoldStatus.HOLD);


            SeatHold updatedSeatHold = seatHoldRepository.save(seatHold);


            String seatType = typeToString(updatedSeatHold.getSeat().getType());
            SeatHoldDTO.SeatHoldResponse updatedResponse = seatHoldMapper.toResponse(
                    updatedSeatHold,
                    seatType,
                    seatHoldResponse.price(),
                    seatHoldResponse.idOrigen(),
                    seatHoldResponse.idDestination()
            );

            updatedSeatHolds.add(updatedResponse);
        }

        return updatedSeatHolds;
    }

    @Scheduled(fixedRate = 30000)
    public void resetExpiredSeatHolds() {
        List<SeatHold> expiredSeatHolds = seatHoldRepository.findExpiredSeatHolds();

        expiredSeatHolds.forEach(seatHold -> {
            seatHold.setStatus(SeatHoldStatus.AVAILABLE);
            seatHold.setExpiresAt(null);
            seatHold.setUser(null);
        });

        seatHoldRepository.saveAll(expiredSeatHolds);
        System.out.println("Reseteados " + expiredSeatHolds.size() + " SeatHolds expirados");
    }
}
