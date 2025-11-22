package com.coopetrania.coopetrania.repositories;

import com.coopetrania.coopetrania.entities.Stop;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface StopRepository extends JpaRepository<Stop, Long> {
    @Query("SELECT s FROM Stop s WHERE s.id IN " +
            "(SELECT MIN(s2.id) FROM Stop s2 GROUP BY s2.name)")
    List<Stop> findDistinctStops();

    List<Stop> findByRouteId(Long routeId);
}
