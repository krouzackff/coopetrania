package com.coopetrania.coopetrania.repositories;

import com.coopetrania.coopetrania.entities.Baggage;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface BaggageRepository extends JpaRepository<Baggage, Long> {
    Optional<Baggage> findBaggagesById(Long id);
    List<Baggage> findByTicketId(Long ticketId);

    List<Baggage> findAllByTicketId(Long ticketId);
}
