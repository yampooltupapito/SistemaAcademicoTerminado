package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.model.Seccion;
import com.example.demo.repository.SeccionRepository;

@Service
public class SeccionService {
	private final SeccionRepository repo;

	public SeccionService(SeccionRepository repo) {
		this.repo = repo;
	}

	public List<Seccion> listarTodos() {
		return repo.findAll();
	}

	public List<Seccion> listarPorPeriodo(Long id) {
		return repo.findByPeriodoId(id);
	}

	public List<Seccion> listarPorDocente(Long id) {
		return repo.findByDocenteId(id);
	}

	public Seccion buscarPorId(Long id) {
		return repo.findById(id).orElseThrow(() -> new RuntimeException("No encontrada"));
	}

	public void guardar(Seccion s) {
		if (s.getPeriodo() != null && "CERRADO".equals(s.getPeriodo().getEstado()))
			throw new RuntimeException("El periodo '" + s.getPeriodo().getNombre() + "' esta CERRADO.");
		repo.save(s);
	}

	public void eliminar(Long id) {
		repo.deleteById(id);
	}
}