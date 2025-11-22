package com.coopetrania.coopetrania.repositories;

import com.coopetrania.coopetrania.entities.Route;
import com.coopetrania.coopetrania.entities.Trip;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TripRepository extends JpaRepository<Trip, Long> {

    List<Trip> findByRoute(Route route);
}
