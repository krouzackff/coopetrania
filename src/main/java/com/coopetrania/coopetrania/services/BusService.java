package com.coopetrania.coopetrania.services;

import com.coopetrania.coopetrania.DTOs.BusDTO;
import java.util.List;

public interface BusService {
    BusDTO.BusResponse createBus(BusDTO.BusCreateRequest request);
    List<BusDTO.BusResponse> findAll();
}