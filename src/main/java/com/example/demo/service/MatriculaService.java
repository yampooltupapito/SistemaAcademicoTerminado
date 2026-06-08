package com.example.demo.service;

import java.time.LocalDate;
import java.util.List;
import org.springframework.stereotype.Service;

import com.example.demo.model.Matricula;
import com.example.demo.model.Seccion;
import com.example.demo.repository.MatriculaRepository;
import com.example.demo.repository.SeccionRepository;

@Service
public class MatriculaService {
	private final MatriculaRepository mRepo;
	private final SeccionRepository sRepo;

	public MatriculaService(MatriculaRepository mRepo, SeccionRepository sRepo) {
		this.mRepo = mRepo;
		this.sRepo = sRepo;
	}

	public List<Matricula> listarTodos() {
		return mRepo.findAll();
	}

	public List<Matricula> listarPorEstudiante(Long id) {
		return mRepo.findByEstudianteId(id);
	}

	public List<Matricula> listarPorDocente(Long id) {
		return mRepo.findBySeccionDocenteId(id);
	}

	public Matricula buscarPorId(Long id) {
		return mRepo.findById(id).orElseThrow(() -> new RuntimeException("No encontrada"));
	}

	public void matricular(Matricula m) {
		Seccion s = m.getSeccion();
		if (!"ABIERTO".equals(s.getPeriodo().getEstado()))
			throw new RuntimeException("El periodo '" + s.getPeriodo().getNombre() + "' esta CERRADO.");
		if (mRepo.existsByEstudianteIdAndSeccionId(m.getEstudiante().getId(), s.getId()))
			throw new RuntimeException("El estudiante ya esta matriculado en esta seccion.");
		if (!s.tieneCupo())
			throw new RuntimeException("La seccion no tiene cupo disponible. Maximo: " + s.getCupoMaximo());
		m.setFechaMatricula(LocalDate.now());
		m.setEstado("MATRICULADO");
		mRepo.save(m);
		s.setCupoOcupado(s.getCupoOcupado() + 1);
		sRepo.save(s);
	}

	public void retirar(Long id) {
		Matricula m = buscarPorId(id);
		if (!"ABIERTO".equals(m.getSeccion().getPeriodo().getEstado()))
			throw new RuntimeException("El periodo esta CERRADO. No se puede retirar.");
		m.setEstado("RETIRADO");
		mRepo.save(m);
		Seccion s = m.getSeccion();
		s.setCupoOcupado(Math.max(0, s.getCupoOcupado() - 1));
		sRepo.save(s);
	}

	public void eliminar(Long id) {
		mRepo.deleteById(id);
	}
}
