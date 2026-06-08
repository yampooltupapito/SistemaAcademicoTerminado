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

import com.example.demo.model.Docente;
import com.example.demo.service.DocenteService;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/docentes")
public class DocenteController {
	private final DocenteService service;

	public DocenteController(DocenteService s) {
		this.service = s;
	}

	@GetMapping
	public String listar(Model model) {
		model.addAttribute("docentes", service.listarTodos());
		return "docentes/list";
	}

	@GetMapping("/nuevo")
	public String nuevo(Model model) {
		model.addAttribute("docente", new Docente());
		return "docentes/form";
	}

	@PostMapping("/guardar")
	public String guardar(@Valid @ModelAttribute Docente docente, BindingResult result, RedirectAttributes flash) {
		if (docente.getId() == null && service.existeDni(docente.getDni()))
			result.rejectValue("dni", "error", "Este DNI ya esta registrado");
		if (result.hasErrors())
			return "docentes/form";
		service.guardar(docente);
		flash.addFlashAttribute("success", "Docente guardado correctamente");
		return "redirect:/docentes";
	}

	@GetMapping("/editar/{id}")
	public String editar(@PathVariable Long id, Model model) {
		model.addAttribute("docente", service.buscarPorId(id));
		return "docentes/form";
	}

	@GetMapping("/eliminar/{id}")
	public String eliminar(@PathVariable Long id, RedirectAttributes flash) {
		try {
			service.eliminar(id);
			flash.addFlashAttribute("success", "Docente eliminado");
		} catch (Exception e) {
			flash.addFlashAttribute("error", "No se puede eliminar: tiene secciones");
		}
		return "redirect:/docentes";
	}
}

