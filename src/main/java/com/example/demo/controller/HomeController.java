package com.example.demo.controller;

import java.util.Optional;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.demo.model.Docente;
import com.example.demo.model.Estudiante;
import com.example.demo.model.Periodo;
import com.example.demo.model.Usuario;
import com.example.demo.service.CarreraService;
import com.example.demo.service.CursoService;
import com.example.demo.service.DocenteService;
import com.example.demo.service.EstudianteService;
import com.example.demo.service.MatriculaService;
import com.example.demo.service.PeriodoService;
import com.example.demo.service.SeccionService;
import com.example.demo.service.UsuarioService;

@Controller
public class HomeController {

	private final CarreraService carreraS;
	private final CursoService cursoS;
	private final EstudianteService estudianteS;
	private final DocenteService docenteS;
	private final PeriodoService periodoS;
	private final SeccionService seccionS;
	private final MatriculaService matriculaS;
	private final UsuarioService usuarioS;

	public HomeController(CarreraService cs, CursoService cus, EstudianteService es, DocenteService ds,
			PeriodoService ps, SeccionService ss, MatriculaService ms, UsuarioService us) {
		carreraS = cs;
		cursoS = cus;
		estudianteS = es;
		docenteS = ds;
		periodoS = ps;
		seccionS = ss;
		matriculaS = ms;
		usuarioS = us;
	}

	@GetMapping("/")
	public String index(Model model, Authentication auth) {
		String rol = auth.getAuthorities().iterator().next().getAuthority();
		Optional<Periodo> periodo = periodoS.obtenerPeriodoAbierto();
		Optional<Usuario> usuario = usuarioS.buscarPorUsername(auth.getName());

		model.addAttribute("periodoAbierto", periodo.orElse(null));
		model.addAttribute("usuarioLogueado", usuario.orElse(null));

		if ("ROLE_COORDINADOR".equals(rol)) {
			model.addAttribute("totalCarreras", carreraS.listarTodos().size());
			model.addAttribute("totalCursos", cursoS.listarTodos().size());
			model.addAttribute("totalEstudiantes", estudianteS.listarTodos().size());
			model.addAttribute("totalDocentes", docenteS.listarTodos().size());
			model.addAttribute("totalSecciones", seccionS.listarTodos().size());
			model.addAttribute("totalMatriculas", matriculaS.listarTodos().size());
			return "index";
		}
		if ("ROLE_DOCENTE".equals(rol) && usuario.isPresent()) {
			Docente d = usuario.get().getDocente();
			if (d != null) {
				model.addAttribute("misSecciones", seccionS.listarPorDocente(d.getId()));
				model.addAttribute("totalEstudiantes", matriculaS.listarPorDocente(d.getId()).size());
			}
			return "index-docente";
		}
		if ("ROLE_ESTUDIANTE".equals(rol) && usuario.isPresent()) {
			Estudiante e = usuario.get().getEstudiante();
			if (e != null)
				model.addAttribute("misMatriculas", matriculaS.listarPorEstudiante(e.getId()));
			return "index-estudiante";
		}
		return "index";
	}

	@GetMapping("/mi-horario")
	public String miHorario(Model model, Authentication auth) {
		usuarioS.buscarPorUsername(auth.getName()).ifPresent(u -> {
			if (u.getDocente() != null) {
				model.addAttribute("secciones", seccionS.listarPorDocente(u.getDocente().getId()));
				model.addAttribute("docente", u.getDocente());
			}
		});
		return "mi-horario";
	}

	@GetMapping("/mis-estudiantes")
	public String misEstudiantes(Model model, Authentication auth) {
		usuarioS.buscarPorUsername(auth.getName()).ifPresent(u -> {
			if (u.getDocente() != null) {
				model.addAttribute("matriculas", matriculaS.listarPorDocente(u.getDocente().getId()));
				model.addAttribute("docente", u.getDocente());
			}
		});
		return "mis-estudiantes";
	}

	@GetMapping("/mis-matriculas")
	public String misMatriculas(Model model, Authentication auth) {
		usuarioS.buscarPorUsername(auth.getName()).ifPresent(u -> {
			if (u.getEstudiante() != null) {
				model.addAttribute("matriculas", matriculaS.listarPorEstudiante(u.getEstudiante().getId()));
				model.addAttribute("estudiante", u.getEstudiante());
			}
		});
		return "mis-matriculas";
	}
}

