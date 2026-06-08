package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.demo.model.Estudiante;
import com.example.demo.service.CarreraService;
import com.example.demo.service.EstudianteService;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/estudiantes")
public class EstudianteController {
	private final EstudianteService estudianteS;
	private final CarreraService carreraS;

	public EstudianteController(EstudianteService es, CarreraService cs) {
		estudianteS = es;
		carreraS = cs;
	}

	@GetMapping
	public String listar(Model model) {
		model.addAttribute("estudiantes", estudianteS.listarTodos());
		return "estudiantes/list";
	}

	@GetMapping("/nuevo")
	public String nuevo(Model model) {
		model.addAttribute("estudiante", new Estudiante());
		model.addAttribute("carreras", carreraS.listarActivos());
		return "estudiantes/form";
	}

	@PostMapping("/guardar")
	public String guardar(@Valid @ModelAttribute Estudiante estudiante, BindingResult result, Model model,
			RedirectAttributes flash) {
		if (estudiante.getId() == null && estudianteS.existeDni(estudiante.getDni()))
			result.rejectValue("dni", "error", "Este DNI ya esta registrado");
		if (estudiante.getId() == null && estudianteS.existeEmail(estudiante.getEmail()))
			result.rejectValue("email", "error", "Este email ya esta registrado");
		if (result.hasErrors()) {
			model.addAttribute("carreras", carreraS.listarActivos());
			return "estudiantes/form";
		}
		estudianteS.guardar(estudiante);
		flash.addFlashAttribute("success", "Estudiante guardado correctamente");
		return "redirect:/estudiantes";
	}

	@GetMapping("/editar/{id}")
	public String editar(@PathVariable Long id, Model model) {
		model.addAttribute("estudiante", estudianteS.buscarPorId(id));
		model.addAttribute("carreras", carreraS.listarActivos());
		return "estudiantes/form";
	}

	@GetMapping("/eliminar/{id}")
	public String eliminar(@PathVariable Long id, RedirectAttributes flash) {
		try {
			estudianteS.eliminar(id);
			flash.addFlashAttribute("success", "Estudiante eliminado");
		} catch (Exception e) {
			flash.addFlashAttribute("error", "No se puede eliminar: tiene matriculas");
		}
		return "redirect:/estudiantes";
	}
}
