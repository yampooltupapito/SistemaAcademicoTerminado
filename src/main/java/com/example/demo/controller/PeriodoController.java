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

import com.example.demo.model.Periodo;
import com.example.demo.service.PeriodoService;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/periodos")
public class PeriodoController {

	private final PeriodoService service;

	public PeriodoController(PeriodoService s) {
		this.service = s;
	}

	@GetMapping
	public String listar(Model model) {
		model.addAttribute("periodos", service.listarTodos());
		model.addAttribute("periodoAbierto", service.obtenerPeriodoAbierto().orElse(null));
		return "periodos/list";
	}

	@GetMapping("/nuevo")
	public String nuevo(Model model) {
		model.addAttribute("periodo", new Periodo());
		return "periodos/form";
	}

	@PostMapping("/guardar")
	public String guardar(@Valid @ModelAttribute Periodo periodo, BindingResult result, RedirectAttributes flash) {
		if (periodo.getId() == null && service.existeNombre(periodo.getNombre()))
			result.rejectValue("nombre", "error", "Este periodo ya existe");
		if (periodo.getFechaInicio() != null && periodo.getFechaFin() != null
				&& periodo.getFechaFin().isBefore(periodo.getFechaInicio()))
			result.rejectValue("fechaFin", "error", "La fecha fin debe ser posterior a la fecha inicio");
		if (result.hasErrors())
			return "periodos/form";
		service.guardar(periodo);
		flash.addFlashAttribute("success", "Periodo guardado correctamente");
		return "redirect:/periodos";
	}

	@GetMapping("/editar/{id}")
	public String editar(@PathVariable Long id, Model model) {
		model.addAttribute("periodo", service.buscarPorId(id));
		return "periodos/form";
	}

	@GetMapping("/eliminar/{id}")
	public String eliminar(@PathVariable Long id, RedirectAttributes flash) {
		try {
			service.eliminar(id);
			flash.addFlashAttribute("success", "Periodo eliminado");
		} catch (Exception e) {
			flash.addFlashAttribute("error", "No se puede eliminar: tiene secciones");
		}
		return "redirect:/periodos";
	}

	@GetMapping("/abrir/{id}")
	public String abrir(@PathVariable Long id, RedirectAttributes flash) {
		try {
			service.abrirPeriodo(id);
			flash.addFlashAttribute("success", "Periodo ABIERTO. Matriculas habilitadas.");
		} catch (Exception e) {
			flash.addFlashAttribute("error", "Error al abrir: " + e.getMessage());
		}
		return "redirect:/periodos";
	}

	@GetMapping("/cerrar/{id}")
	public String cerrar(@PathVariable Long id, RedirectAttributes flash) {
		try {
			service.cerrarPeriodo(id);
			flash.addFlashAttribute("success", "Periodo CERRADO. Matriculas bloqueadas.");
		} catch (Exception e) {
			flash.addFlashAttribute("error", "Error al cerrar: " + e.getMessage());
		}
		return "redirect:/periodos";
	}
}
