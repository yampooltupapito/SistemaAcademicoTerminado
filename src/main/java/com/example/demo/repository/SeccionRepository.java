package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.Seccion;

public interface SeccionRepository extends JpaRepository<Seccion, Long> {
    List<Seccion> findByPeriodoId(Long periodoId);
    List<Seccion> findByDocenteId(Long docenteId);
}