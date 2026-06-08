package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.Carrera;

public interface CarreraRepository extends JpaRepository<Carrera, Long> {
	boolean existsByCodigo(String codigo);

	boolean existsByNombre(String nombre);
}