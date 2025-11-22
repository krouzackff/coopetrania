package com.coopetrania.coopetrania.repositories;

import com.coopetrania.coopetrania.entities.User;
import com.coopetrania.coopetrania.utilities.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
    boolean existsByEmail(String email);
    List<User> findAllByRole(Role role);
    List<User> findByStatus(String status);

    Optional<User> findByPhone(String phone);
}
