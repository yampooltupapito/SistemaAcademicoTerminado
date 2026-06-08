package com.example.demo.service;

import java.util.List;
import org.springframework.stereotype.Service;

import com.example.demo.model.Docente;
import com.example.demo.repository.DocenteRepository;

@Service
public class DocenteService {
	private final DocenteRepository repo;

	public DocenteService(DocenteRepository repo) {
		this.repo = repo;
	}

	public List<Docente> listarTodos() {
		return repo.findAll();
	}

	public Docente buscarPorId(Long id) {
		return repo.findById(id).orElseThrow(() -> new RuntimeException("No encontrado"));
	}

	public void guardar(Docente d) {
		repo.save(d);
	}

	public void eliminar(Long id) {
		repo.deleteById(id);
	}

	public boolean existeDni(String d) {
		return repo.existsByDni(d);
	}
}