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

import com.example.demo.model.Curso;
import com.example.demo.service.CarreraService;
import com.example.demo.service.CicloService;
import com.example.demo.service.CursoService;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/cursos")
public class CursoController {

	private final CursoService cursoS;
	private final CicloService cicloS;
	private final CarreraService carreraS;

	public CursoController(CursoService cs, CicloService cis, CarreraService crs) {
		cursoS = cs;
		cicloS = cis;
		carreraS = crs;
	}

	@GetMapping
	public String listar(Model model) {
		model.addAttribute("cursos", cursoS.listarTodos());
		model.addAttribute("carreras", carreraS.listarActivos());
		return "cursos/list";
	}

	@GetMapping("/nuevo")
	public String nuevo(Model model) {
		model.addAttribute("curso", new Curso());
		model.addAttribute("carreras", carreraS.listarActivos());
		model.addAttribute("ciclos", cicloS.listarTodos());
		return "cursos/form";
	}

	@PostMapping("/guardar")
	public String guardar(@Valid @ModelAttribute Curso curso, BindingResult result, Model model,
			RedirectAttributes flash) {
		if (curso.getId() == null && cursoS.existeCodigo(curso.getCodigo()))
			result.rejectValue("codigo", "error", "Este codigo ya esta en uso");
		if (result.hasErrors()) {
			model.addAttribute("carreras", carreraS.listarActivos());
			model.addAttribute("ciclos", cicloS.listarTodos());
			return "cursos/form";
		}
		cursoS.guardar(curso);
		flash.addFlashAttribute("success", "Curso guardado correctamente");
		return "redirect:/cursos";
	}

	@GetMapping("/editar/{id}")
	public String editar(@PathVariable Long id, Model model) {
		model.addAttribute("curso", cursoS.buscarPorId(id));
		model.addAttribute("carreras", carreraS.listarActivos());
		model.addAttribute("ciclos", cicloS.listarTodos());
		return "cursos/form";
	}

	@GetMapping("/eliminar/{id}")
	public String eliminar(@PathVariable Long id, RedirectAttributes flash) {
		try {
			cursoS.eliminar(id);
			flash.addFlashAttribute("success", "Curso eliminado");
		} catch (Exception e) {
			flash.addFlashAttribute("error", "No se puede eliminar: tiene secciones");
		}
		return "redirect:/cursos";
	}
}


