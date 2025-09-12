package com.juliorealiquez.mechanicalWorkshop.repository;

import com.juliorealiquez.mechanicalWorkshop.model.Repuesto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RepuestoRepository extends JpaRepository<Repuesto, Integer> {
    Optional<Repuesto> findByNombreRepuesto(String nombreRepuesto);
}