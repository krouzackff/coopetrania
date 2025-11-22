package com.coopetrania.coopetrania.repositories;

import com.coopetrania.coopetrania.entities.Route;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface RouteRepository extends JpaRepository<Route, Long> {
    @Query("SELECT DISTINCT r FROM Route r " +
            "JOIN r.stops stop1 " +
            "JOIN r.stops stop2 " +
            "WHERE stop1.name = :origin " +
            "AND stop2.name = :destination " +
            "AND stop1.order < stop2.order")
    List<Route> findByOriginAndDestination(@Param("origin") String origin,
                                           @Param("destination") String destination);
}
