package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.Aula;

public interface AulaRepository extends JpaRepository<Aula, Long> {
	boolean existsByCodigo(String codigo);
}