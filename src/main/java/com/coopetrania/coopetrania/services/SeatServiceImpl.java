package com.coopetrania.coopetrania.services;

import com.coopetrania.coopetrania.DTOs.SeatDTO;
import com.coopetrania.coopetrania.entities.Bus;
import com.coopetrania.coopetrania.entities.Seat;
import com.coopetrania.coopetrania.repositories.BusRepository;
import com.coopetrania.coopetrania.repositories.SeatRepository;
import com.coopetrania.coopetrania.services.mapper.SeatMapper;
import com.coopetrania.coopetrania.utilities.Type;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class SeatServiceImpl {
    private final SeatRepository seatRepository;
    private final SeatMapper seatMapper;
    private final BusRepository busRepository;

    public List<SeatDTO.SeatResponse> createSeats(List<SeatDTO.SeatCreateRequest> requests) {
        return requests.stream()
                .map(request -> {
                    Type type = asignadorDeTipo(request.type());
                    Bus bus = busRepository.findById(request.bus()).orElseThrow(() -> new RuntimeException("No se encontro el bus"));
                    Seat seat = seatMapper.toEntity(request, type, bus);
                    return seatRepository.save(seat);
                })
                .map(savedSeat -> {
                    Type type = savedSeat.getType();
                    return seatMapper.toResponse(savedSeat, tipoString(type));
                })
                .toList();
    }

    public Type asignadorDeTipo(String type){
        if (type.equals("PREFERENTIAL")){
            return Type.PREFERENTIAL;
        }else return Type.STANDARD;
    }

    public String tipoString(Type type){
        if (type.equals(Type.PREFERENTIAL)){
            return "PREFERENTIAL";
        }else return "STANDARD";
    }
}
