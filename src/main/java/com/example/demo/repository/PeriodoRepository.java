package com.example.demo.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.Periodo;

public interface PeriodoRepository extends JpaRepository<Periodo, Long> {
    boolean existsByNombre(String nombre);
    Optional<Periodo> findFirstByEstado(String estado);
}