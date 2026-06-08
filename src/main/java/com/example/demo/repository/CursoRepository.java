package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.Curso;

public interface CursoRepository extends JpaRepository<Curso, Long> {
    boolean existsByCodigo(String codigo);
    List<Curso> findByCicloId(Long cicloId);
    List<Curso> findByCicloCarreraId(Long carreraId);
}