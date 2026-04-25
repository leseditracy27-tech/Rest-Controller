package com.example.crudapp.repository;

import com.example.crudapp.model.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

   // =========================
   // AUTH / LOOKUP
   // =========================
   Optional<User> findByEmail(String email);

   // =========================
   // SEARCH (PAGINATED ONLY - CLEAN VERSION)
   // =========================
   Page<User> findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(
           String firstName,
           String lastName,
           Pageable pageable
   );

   // =========================
   // STATS
   // =========================
   long countByRoles_Name(String roleName);
}