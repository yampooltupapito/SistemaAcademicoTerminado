package com.example.demo.service;

import java.util.List;
import org.springframework.stereotype.Service;

import com.example.demo.model.Carrera;
import com.example.demo.repository.CarreraRepository;

@Service
public class CarreraService {
	private final CarreraRepository repo;

	public CarreraService(CarreraRepository repo) {
		this.repo = repo;
	}

	public List<Carrera> listarTodos() {
		return repo.findAll();
	}

	public List<Carrera> listarActivos() {
		return repo.findAll().stream().filter(c -> "ACTIVO".equals(c.getEstado())).toList();
	}

	public Carrera buscarPorId(Long id) {
		return repo.findById(id).orElseThrow(() -> new RuntimeException("No encontrada"));
	}

	public void guardar(Carrera c) {
		repo.save(c);
	}

	public void eliminar(Long id) {
		repo.deleteById(id);
	}

	public boolean existeCodigo(String c) {
		return repo.existsByCodigo(c);
	}

	public boolean existeNombre(String n) {
		return repo.existsByNombre(n);
	}
}