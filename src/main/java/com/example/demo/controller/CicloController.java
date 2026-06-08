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

import com.example.demo.model.Ciclo;
import com.example.demo.service.CarreraService;
import com.example.demo.service.CicloService;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/ciclos")
public class CicloController {

	private final CicloService cicloS;
	private final CarreraService carreraS;

	public CicloController(CicloService cs, CarreraService crs) {
		cicloS = cs;
		carreraS = crs;
	}

	@GetMapping
	public String listar(Model model) {
		model.addAttribute("ciclos", cicloS.listarTodos());
		model.addAttribute("carreras", carreraS.listarActivos());
		return "ciclos/list";
	}

	@GetMapping("/nuevo")
	public String nuevo(Model model) {
		model.addAttribute("ciclo", new Ciclo());
		model.addAttribute("carreras", carreraS.listarActivos());
		return "ciclos/form";
	}

	@PostMapping("/guardar")
	public String guardar(@Valid @ModelAttribute Ciclo ciclo, BindingResult result, Model model,
			RedirectAttributes flash) {
		if (ciclo.getId() == null && ciclo.getCarrera() != null && ciclo.getNumeroCiclo() != null
				&& cicloS.existeCicloEnCarrera(ciclo.getNumeroCiclo(), ciclo.getCarrera().getId()))
			result.rejectValue("numeroCiclo", "error", "Este ciclo ya existe en la carrera");
		if (result.hasErrors()) {
			model.addAttribute("carreras", carreraS.listarActivos());
			return "ciclos/form";
		}
		cicloS.guardar(ciclo);
		flash.addFlashAttribute("success", "Ciclo guardado correctamente");
		return "redirect:/ciclos";
	}

	@GetMapping("/editar/{id}")
	public String editar(@PathVariable Long id, Model model) {
		model.addAttribute("ciclo", cicloS.buscarPorId(id));
		model.addAttribute("carreras", carreraS.listarActivos());
		return "ciclos/form";
	}

	@GetMapping("/eliminar/{id}")
	public String eliminar(@PathVariable Long id, RedirectAttributes flash) {
		try {
			cicloS.eliminar(id);
			flash.addFlashAttribute("success", "Ciclo eliminado");
		} catch (Exception e) {
			flash.addFlashAttribute("error", "No se puede eliminar: tiene cursos");
		}
		return "redirect:/ciclos";
	}
}

