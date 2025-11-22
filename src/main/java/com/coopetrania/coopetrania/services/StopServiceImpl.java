package com.coopetrania.coopetrania.services;

import com.coopetrania.coopetrania.DTOs.StopDTO;
import com.coopetrania.coopetrania.entities.Route;
import com.coopetrania.coopetrania.entities.Stop;
import com.coopetrania.coopetrania.repositories.RouteRepository;
import com.coopetrania.coopetrania.repositories.StopRepository;
import com.coopetrania.coopetrania.services.mapper.StopMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class StopServiceImpl {
    private final StopMapper stopMapper;
    private final StopRepository stopRepository;
    private final RouteRepository routeRepository;

    public List<StopDTO.StopResponse> getAllDiferents(){
        try {
            return stopRepository.findDistinctStops().stream()
                    .map(stopMapper::toResponse)
                    .toList();
        } catch (Exception e) {
            throw new DataAccessException("Error al obtener las rutas desde la base de datos") {
            };
        }
    }

//    @Transactional
//    public StopDTO.StopResponse create(StopDTO.StopCreateRequest request){
//        Route route = routeRepository.findById(request.routeId()).orElseThrow(() -> new RuntimeException("No se encontro el repositorio"));
//        Stop stop = stopMapper.toEntity(request, route);
//        Stop saved = stopRepository.save(stop);
//        return stopMapper.toResponse(saved);
//    }


}
