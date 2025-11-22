package com.coopetrania.coopetrania.repositories;

import com.coopetrania.coopetrania.entities.SeatHold;
import com.coopetrania.coopetrania.entities.Trip;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface SeatHoldRepository extends JpaRepository<SeatHold, Long> {
    List<SeatHold> findByTrip(Trip trip);

    @Query("SELECT sh FROM SeatHold sh WHERE sh.trip = :trip AND " +
            "(sh.expiresAt IS NULL OR sh.expiresAt < CURRENT_TIMESTAMP OR sh.status = 'AVAILABLE')")
    List<SeatHold> findAvailableByTrip(@Param("trip") Trip trip);

    @Query("SELECT sh FROM SeatHold sh WHERE sh.expiresAt IS NOT NULL AND sh.expiresAt < CURRENT_TIMESTAMP AND sh.status != 'AVAILABLE'")
    List<SeatHold> findExpiredSeatHolds();
}
