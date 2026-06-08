package com.trips.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.trips.model.Rol;

public interface RolRepository extends JpaRepository<Rol, Long> {
}