package com.example.demo.service;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;

import com.example.demo.model.Ciclo;
import com.example.demo.repository.CicloRepository;

@Service
public class CicloService {
	private final CicloRepository repo;

	public CicloService(CicloRepository repo) {
		this.repo = repo;
	}

	public List<Ciclo> listarTodos() {
		return repo.findAll();
	}

	public List<Ciclo> listarPorCarrera(Long id) {
		return repo.findByCarreraIdOrderByNumeroCicloAsc(id);
	}

	public Ciclo buscarPorId(Long id) {
		return repo.findById(id).orElseThrow(() -> new RuntimeException("No encontrado"));
	}

	public void guardar(Ciclo c) {
		repo.save(c);
	}

	public void eliminar(Long id) {
		repo.deleteById(id);
	}

	public boolean existeCicloEnCarrera(Integer n, Long cId) {
		return repo.existsByNumeroCicloAndCarreraId(n, cId);
	}

	public List<Integer> numerosDisponibles(Long cId, Integer total) {
		List<Integer> usados = repo.findByCarreraIdOrderByNumeroCicloAsc(cId).stream().map(Ciclo::getNumeroCiclo)
				.toList();
		List<Integer> disp = new ArrayList<>();
		int max = (total != null && total <= 10) ? total : 10;
		for (int i = 1; i <= max; i++)
			if (!usados.contains(i))
				disp.add(i);
		return disp;
	}
}