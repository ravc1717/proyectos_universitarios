package com.tecnova.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.tecnova.model.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
}