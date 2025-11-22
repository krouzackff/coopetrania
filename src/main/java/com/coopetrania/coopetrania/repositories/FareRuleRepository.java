package com.coopetrania.coopetrania.repositories;

import com.coopetrania.coopetrania.entities.FareRule;
import com.coopetrania.coopetrania.entities.Route;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface FareRuleRepository extends JpaRepository<FareRule, Long> {
    List<FareRule> findAllByRoute(Route route);

    List<FareRule> findAllByRouteId(Long routeId);

    @Query("SELECT fr FROM FareRule fr " +
            "WHERE fr.fromStop.id = :fromStopId " +
            "AND fr.toStop.id = :toStopId")
    Optional<FareRule> getBetween(@Param("fromStopId") Long fromStopId,
                                  @Param("toStopId") Long toStopId);
}
