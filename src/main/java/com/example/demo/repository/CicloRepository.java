package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.Ciclo;

public interface CicloRepository extends JpaRepository<Ciclo, Long> {
    List<Ciclo> findByCarreraIdOrderByNumeroCicloAsc(Long carreraId);
    boolean existsByNumeroCicloAndCarreraId(Integer numeroCiclo, Long carreraId);
}