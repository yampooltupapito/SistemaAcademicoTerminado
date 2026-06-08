package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.demo.model.Matricula;
import com.example.demo.service.EstudianteService;
import com.example.demo.service.MatriculaService;
import com.example.demo.service.PeriodoService;
import com.example.demo.service.SeccionService;

@Controller
@RequestMapping("/matriculas")
public class MatriculaController {
	private final MatriculaService matriculaS;
	private final EstudianteService estudianteS;
	private final SeccionService seccionS;
	private final PeriodoService periodoS;

	public MatriculaController(MatriculaService ms, EstudianteService es, SeccionService ss, PeriodoService ps) {
		matriculaS = ms;
		estudianteS = es;
		seccionS = ss;
		periodoS = ps;
	}

	@GetMapping
	public String listar(Model model) {
		model.addAttribute("matriculas", matriculaS.listarTodos());
		model.addAttribute("periodoAbierto", periodoS.obtenerPeriodoAbierto().orElse(null));
		return "matricula/list";
	}

	@GetMapping("/nuevo")
	public String nuevo(Model model) {
		if (!periodoS.hayPeriodoAbierto()) {
			model.addAttribute("error", "No hay periodo ABIERTO. Debe abrir un periodo primero.");
			model.addAttribute("matriculas", matriculaS.listarTodos());
			model.addAttribute("periodoAbierto", null);
			return "matricula/list";
		}
		Long pid = periodoS.obtenerPeriodoAbierto().get().getId();
		model.addAttribute("matricula", new Matricula());
		model.addAttribute("estudiantes", estudianteS.listarTodos());
		model.addAttribute("secciones", seccionS.listarPorPeriodo(pid));
		model.addAttribute("periodoAbierto", periodoS.obtenerPeriodoAbierto().get());
		return "matricula/form";
	}

	@PostMapping("/guardar")
	public String guardar(@ModelAttribute Matricula matricula,
			@RequestParam(value = "estudianteId", required = false) Long eid,
			@RequestParam(value = "seccionId", required = false) Long sid, RedirectAttributes flash, Model model) {
		if (eid == null || sid == null) {
			model.addAttribute("error", "Debe seleccionar estudiante y sección");
			model.addAttribute("estudiantes", estudianteS.listarTodos());
			model.addAttribute("secciones", seccionS.listarTodos()); // O filtrar por periodo abierto
			return "matricula/form";
		}
		matricula.setEstudiante(estudianteS.buscarPorId(eid));
		matricula.setSeccion(seccionS.buscarPorId(sid));
		try {
			matriculaS.matricular(matricula);
			flash.addFlashAttribute("success", "Matricula registrada correctamente");
			return "redirect:/matriculas";
		} catch (RuntimeException e) {
			model.addAttribute("error", e.getMessage());
			model.addAttribute("estudiantes", estudianteS.listarTodos());
			model.addAttribute("secciones", seccionS.listarPorPeriodo(matricula.getSeccion().getPeriodo().getId()));
			return "matricula/form";
		}
	}

	@GetMapping("/retirar/{id}")
	public String retirar(@PathVariable Long id, RedirectAttributes flash) {
		try {
			matriculaS.retirar(id);
			flash.addFlashAttribute("success", "Estudiante retirado");
		} catch (RuntimeException e) {
			flash.addFlashAttribute("error", e.getMessage());
		}
		return "redirect:/matriculas";
	}

	@GetMapping("/eliminar/{id}")
	public String eliminar(@PathVariable Long id, RedirectAttributes flash) {
		try {
			matriculaS.eliminar(id);
			flash.addFlashAttribute("success", "Matricula eliminada");
		} catch (Exception e) {
			flash.addFlashAttribute("error", "Error al eliminar");
		}
		return "redirect:/matriculas";
	}
}
