package com.example.demo.service;

import java.util.List;
import org.springframework.stereotype.Service;

import com.example.demo.model.Estudiante;
import com.example.demo.repository.EstudianteRepository;

@Service
public class EstudianteService {
	private final EstudianteRepository repo;

	public EstudianteService(EstudianteRepository repo) {
		this.repo = repo;
	}

	public List<Estudiante> listarTodos() {
		return repo.findAll();
	}

	public Estudiante buscarPorId(Long id) {
		return repo.findById(id).orElseThrow(() -> new RuntimeException("No encontrado"));
	}

	public void guardar(Estudiante e) {
		repo.save(e);
	}

	public void eliminar(Long id) {
		repo.deleteById(id);
	}

	public boolean existeDni(String d) {
		return repo.existsByDni(d);
	}

	public boolean existeEmail(String e) {
		return repo.existsByEmail(e);
	}
}