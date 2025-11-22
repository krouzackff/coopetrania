package com.coopetrania.coopetrania.services;
//
import com.coopetrania.coopetrania.DTOs.RouteDTO;
import com.coopetrania.coopetrania.DTOs.StopDTO;
import com.coopetrania.coopetrania.entities.FareRule;
import com.coopetrania.coopetrania.entities.Route;
import com.coopetrania.coopetrania.entities.Stop;
import com.coopetrania.coopetrania.repositories.FareRuleRepository;
import com.coopetrania.coopetrania.repositories.RouteRepository;
import com.coopetrania.coopetrania.repositories.StopRepository;
import com.coopetrania.coopetrania.services.mapper.RouteMapper;
import com.coopetrania.coopetrania.services.mapper.StopMapper;
import com.coopetrania.coopetrania.utilities.DynamicPricing;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;
//
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

//
@RequiredArgsConstructor
@Service
public class RouteServiceImpl {
    private final RouteRepository routeRepository;
    private final RouteMapper routeMapper;
    private final StopMapper stopMapper;
    private final StopRepository stopRepository;
    private final FareRuleRepository fareRuleRepository;

    public RouteDTO.RouteResponse create(RouteDTO.RouteRequest request, List<StopDTO.StopCreateRequest> stopsRequest){
        Route route = routeMapper.toEntity(request);
        Route save = routeRepository.save(route);
        for(StopDTO.StopCreateRequest stopCreateRequest : stopsRequest){
            Stop stop = stopMapper.toEntity(stopCreateRequest, save);
            Stop savedStop = stopRepository.save(stop);
        }
        save = routeRepository.findById(save.getId()).orElseThrow(() -> new RuntimeException("No se encontro la ruta"));
        save.getStops().size();
        RouteDTO.RouteResponse response = routeMapper.toResponse(save);
        System.out.println("Stops = " + response.stops());
        List<Stop> stops = stopRepository.findByRouteId(save.getId());
        System.out.println("Stops encontradas: " + stops.size());

        createFareRules(stops, save);
        return routeMapper.toResponse(save);
    }

    private void createFareRules(List<Stop> stops, Route route) {
        if (stops == null || stops.size() < 2) return;

        List<FareRule> fareRules = new ArrayList<>();
        List<Stop> sortedStops = stops.stream()
                .sorted(Comparator.comparing(Stop::getOrder))
                .collect(Collectors.toList());

        for (int i = 0; i < sortedStops.size(); i++) {
            for (int j = i + 1; j < sortedStops.size(); j++) {
                FareRule fareRule = new FareRule();
                fareRule.setRoute(route);
                fareRule.setFromStop(sortedStops.get(i));
                fareRule.setToStop(sortedStops.get(j));

                // Estructura base para que el usuario complete
                fareRule.setBasePrice(0.0); // Precio a definir por usuario

                fareRule.setDynamicPricing(DynamicPricing.STANDARD);

                fareRules.add(fareRule);
            }
        }

        fareRuleRepository.saveAll(fareRules);
    }

    public List<RouteDTO.RouteResponse> getAll(){
        try {
            return routeRepository.findAll().stream()
                    .map(routeMapper::toResponse)
                    .toList();
        } catch (Exception e) {
            throw new DataAccessException("Error al obtener las rutas desde la base de datos") {
            };
        }
    }

//    public RouteDTO.RouteResponse getById(Long id){
//        return routeRepository.findById(id).orElseThrow(() -> new RouteNotFoundException("Ruta " + id + "no encontrada"));
//    }
}
