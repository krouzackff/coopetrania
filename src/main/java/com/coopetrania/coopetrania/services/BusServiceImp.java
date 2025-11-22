package com.coopetrania.coopetrania.services;

import com.coopetrania.coopetrania.DTOs.BusDTO;
import com.coopetrania.coopetrania.DTOs.UserDTO;
import com.coopetrania.coopetrania.entities.Bus;
import com.coopetrania.coopetrania.repositories.BusRepository;
import com.coopetrania.coopetrania.services.mapper.BusMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class BusServiceImp {
    private final BusRepository busRepository;
    private final BusMapper busMapper;

    public BusDTO.BusResponse createBus(BusDTO.BusCreateRequest request){
        Bus bus = busMapper.toEntity(request);
        Bus saved = busRepository.save(bus);
        return busMapper.toResponse(saved);
    }


    public List<BusDTO.BusResponse> findAll(){
        return busRepository.findAll().stream().map(busMapper::toResponse).toList();
    }
}
