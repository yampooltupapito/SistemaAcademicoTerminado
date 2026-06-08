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

import com.example.demo.model.Carrera;
import com.example.demo.service.CarreraService;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/carreras")
public class CarreraController {

	private final CarreraService service;

	public CarreraController(CarreraService s) {
		this.service = s;
	}

	@GetMapping
	public String listar(Model model) {
		model.addAttribute("carreras", service.listarTodos());
		return "carreras/list";
	}

	@GetMapping("/nuevo")
	public String nuevo(Model model) {
		model.addAttribute("carrera", new Carrera());
		return "carreras/form";
	}

	@PostMapping("/guardar")
	public String guardar(@Valid @ModelAttribute Carrera carrera, BindingResult result, RedirectAttributes flash) {
		if (carrera.getId() == null && service.existeCodigo(carrera.getCodigo()))
			result.rejectValue("codigo", "error", "Este codigo ya existe");
		if (carrera.getId() == null && service.existeNombre(carrera.getNombre()))
			result.rejectValue("nombre", "error", "Esta carrera ya existe");
		if (result.hasErrors())
			return "carreras/form";
		service.guardar(carrera);
		flash.addFlashAttribute("success", "Carrera guardada correctamente");
		return "redirect:/carreras";
	}

	@GetMapping("/editar/{id}")
	public String editar(@PathVariable Long id, Model model) {
		model.addAttribute("carrera", service.buscarPorId(id));
		return "carreras/form";
	}

	@GetMapping("/eliminar/{id}")
	public String eliminar(@PathVariable Long id, RedirectAttributes flash) {
		try {
			service.eliminar(id);
			flash.addFlashAttribute("success", "Carrera eliminada");
		} catch (Exception e) {
			flash.addFlashAttribute("error", "No se puede eliminar: tiene datos asociados");
		}
		return "redirect:/carreras";
	}
}