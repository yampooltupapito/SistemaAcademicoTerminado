package com.example.demo.service;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;

import com.example.demo.model.Periodo;
import com.example.demo.repository.PeriodoRepository;

@Service
public class PeriodoService {
	private final PeriodoRepository repo;

	public PeriodoService(PeriodoRepository repo) {
		this.repo = repo;
	}

	public List<Periodo> listarTodos() {
		return repo.findAll();
	}

	public Periodo buscarPorId(Long id) {
		return repo.findById(id).orElseThrow(() -> new RuntimeException("No encontrado"));
	}

	public void guardar(Periodo p) {
		repo.save(p);
	}

	public void eliminar(Long id) {
		repo.deleteById(id);
	}

	public boolean existeNombre(String n) {
		return repo.existsByNombre(n);
	}

	public Optional<Periodo> obtenerPeriodoAbierto() {
		return repo.findFirstByEstado("ABIERTO");
	}

	public boolean hayPeriodoAbierto() {
		return repo.findFirstByEstado("ABIERTO").isPresent();
	}

	public void abrirPeriodo(Long id) {
		repo.findFirstByEstado("ABIERTO").ifPresent(a -> {
			if (!a.getId().equals(id)) {
				a.setEstado("CERRADO");
				repo.save(a);
			}
		});
		Periodo p = buscarPorId(id);
		p.setEstado("ABIERTO");
		repo.save(p);
	}

	public void cerrarPeriodo(Long id) {
		Periodo p = buscarPorId(id);
		p.setEstado("CERRADO");
		repo.save(p);
	}
}