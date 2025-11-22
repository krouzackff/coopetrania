package com.coopetrania.coopetrania.services;

import com.coopetrania.coopetrania.DTOs.TripDTO;
import com.coopetrania.coopetrania.entities.Bus;
import com.coopetrania.coopetrania.entities.Trip;

public interface TripService {
    TripDTO.TripResponse createTrip(TripDTO.TripRequest request);
    void createSeatHoldsForTrip(Trip trip, Bus bus);
    TripDTO.TripResponse getTrip(Long id);
}
