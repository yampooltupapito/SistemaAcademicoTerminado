package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.demo.model.Usuario;
import com.example.demo.service.DocenteService;
import com.example.demo.service.EstudianteService;
import com.example.demo.service.UsuarioService;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/usuarios")
public class UsuarioController {

	private final UsuarioService usuarioS;
	private final DocenteService docenteS;
	private final EstudianteService estudianteS;

	public UsuarioController(UsuarioService us, DocenteService ds, EstudianteService es) {
		usuarioS = us;
		docenteS = ds;
		estudianteS = es;
	}

	@GetMapping
	public String listar(Model model) {
		model.addAttribute("usuarios", usuarioS.listarTodos());
		return "usuarios/list";
	}

	@GetMapping("/nuevo")
	public String nuevo(Model model) {
		model.addAttribute("usuario", new Usuario());
		model.addAttribute("docentes", docenteS.listarTodos());
		model.addAttribute("estudiantes", estudianteS.listarTodos());
		return "usuarios/form";
	}

	@PostMapping("/guardar")
	public String guardar(@Valid @ModelAttribute Usuario usuario, BindingResult result,
			@RequestParam(value = "docenteId", required = false) Long docenteId,
			@RequestParam(value = "estudianteId", required = false) Long estudianteId, Model model,
			RedirectAttributes flash) {

		if (usuarioS.existeUsername(usuario.getUsername()))
			result.rejectValue("username", "error", "Este username ya esta en uso");

		if (result.hasErrors()) {
			model.addAttribute("docentes", docenteS.listarTodos());
			model.addAttribute("estudiantes", estudianteS.listarTodos());
			return "usuarios/form";
		}

		if ("DOCENTE".equals(usuario.getRol()) && docenteId != null)
			usuario.setDocente(docenteS.buscarPorId(docenteId));
		if ("ESTUDIANTE".equals(usuario.getRol()) && estudianteId != null)
			usuario.setEstudiante(estudianteS.buscarPorId(estudianteId));

		usuarioS.guardar(usuario);
		flash.addFlashAttribute("success", "Usuario creado correctamente");
		return "redirect:/usuarios";
	}

	@GetMapping("/eliminar/{id}")
	public String eliminar(@PathVariable Long id, RedirectAttributes flash) {
		try {
			usuarioS.eliminar(id);
			flash.addFlashAttribute("success", "Usuario eliminado");
		} catch (Exception e) {
			flash.addFlashAttribute("error", "No se puede eliminar");
		}
		return "redirect:/usuarios";
	}
}