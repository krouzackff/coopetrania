package com.coopetrania.coopetrania.repositories;

import com.coopetrania.coopetrania.entities.Bus;
import com.coopetrania.coopetrania.entities.Seat;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SeatRepository extends JpaRepository<Seat, Long> {
    List<Seat> findByBusId(Long busId);

    Integer countSeatsByBus(Bus bus);
}
