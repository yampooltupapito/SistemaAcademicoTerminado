package com.example.demo.service;

import java.util.List;
import org.springframework.stereotype.Service;

import com.example.demo.model.Aula;
import com.example.demo.repository.AulaRepository;

@Service
public class AulaService {
	private final AulaRepository repo;

	public AulaService(AulaRepository repo) {
		this.repo = repo;
	}

	public List<Aula> listarTodos() {
		return repo.findAll();
	}

	public Aula buscarPorId(Long id) {
		return repo.findById(id).orElseThrow(() -> new RuntimeException("No encontrada"));
	}

	public void guardar(Aula a) {
		repo.save(a);
	}

	public void eliminar(Long id) {
		repo.deleteById(id);
	}

	public boolean existeCodigo(String c) {
		return repo.existsByCodigo(c);
	}
}