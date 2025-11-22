package com.coopetrania.coopetrania.repositories;

import com.coopetrania.coopetrania.entities.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TicketRepository extends JpaRepository<Ticket, Long> {
}
