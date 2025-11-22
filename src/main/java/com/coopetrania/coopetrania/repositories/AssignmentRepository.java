package com.coopetrania.coopetrania.repositories;

import com.coopetrania.coopetrania.entities.Assignment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AssignmentRepository extends JpaRepository<Assignment, Long> {
    Optional<Assignment> findAssignmentsById(Long id);
    List<Assignment> findAssignmentsByDriverId(Long driverId);

    Optional<Assignment> findByTripId(Long tripId);
}
