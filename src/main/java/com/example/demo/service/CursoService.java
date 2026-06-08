package com.example.demo.service;

import java.util.List;
import org.springframework.stereotype.Service;

import com.example.demo.model.Curso;
import com.example.demo.repository.CursoRepository;

@Service
public class CursoService {
	private final CursoRepository repo;

	public CursoService(CursoRepository repo) {
		this.repo = repo;
	}

	public List<Curso> listarTodos() {
		return repo.findAll();
	}

	public List<Curso> listarPorCiclo(Long id) {
		return repo.findByCicloId(id);
	}

	public List<Curso> listarPorCarrera(Long id) {
		return repo.findByCicloCarreraId(id);
	}

	public Curso buscarPorId(Long id) {
		return repo.findById(id).orElseThrow(() -> new RuntimeException("No encontrado"));
	}

	public void guardar(Curso c) {
		repo.save(c);
	}

	public void eliminar(Long id) {
		repo.deleteById(id);
	}

	public boolean existeCodigo(String c) {
		return repo.existsByCodigo(c);
	}
}