package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.Matricula;

public interface MatriculaRepository extends JpaRepository<Matricula, Long> {
    List<Matricula> findByEstudianteId(Long estudianteId);
    boolean existsByEstudianteIdAndSeccionId(Long estudianteId, Long seccionId);
    List<Matricula> findBySeccionDocenteId(Long docenteId);
}
