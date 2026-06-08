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

import com.example.demo.model.Aula;
import com.example.demo.service.AulaService;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/aulas")
public class AulaController {
	private final AulaService service;

	public AulaController(AulaService s) {
		this.service = s;
	}

	@GetMapping
	public String listar(Model model) {
		model.addAttribute("aulas", service.listarTodos());
		return "aulas/list";
	}

	@GetMapping("/nuevo")
	public String nuevo(Model model) {
		model.addAttribute("aula", new Aula());
		return "aulas/form";
	}

	@PostMapping("/guardar")
	public String guardar(@Valid @ModelAttribute Aula aula, BindingResult result, RedirectAttributes flash) {
		if (aula.getId() == null && service.existeCodigo(aula.getCodigo()))
			result.rejectValue("codigo", "error", "Este codigo ya esta en uso");
		if (result.hasErrors())
			return "aulas/form";
		service.guardar(aula);
		flash.addFlashAttribute("success", "Aula guardada correctamente");
		return "redirect:/aulas";
	}

	@GetMapping("/editar/{id}")
	public String editar(@PathVariable Long id, Model model) {
		model.addAttribute("aula", service.buscarPorId(id));
		return "aulas/form";
	}

	@GetMapping("/eliminar/{id}")
	public String eliminar(@PathVariable Long id, RedirectAttributes flash) {
		try {
			service.eliminar(id);
			flash.addFlashAttribute("success", "Aula eliminada");
		} catch (Exception e) {
			flash.addFlashAttribute("error", "No se puede eliminar: tiene secciones");
		}
		return "redirect:/aulas";
	}
}

