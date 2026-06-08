package com.example.demo.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.example.demo.model.Usuario;
import com.example.demo.repository.UsuarioRepository;

@Component
public class DataInitializer implements CommandLineRunner {

	private final UsuarioRepository repo;
	private final PasswordEncoder encoder;

	public DataInitializer(UsuarioRepository repo, PasswordEncoder encoder) {
		this.repo = repo;
		this.encoder = encoder;
	}

	@Override
	public void run(String... args) {
		if (!repo.existsByUsername("coordinador")) {
			Usuario u = new Usuario();
			u.setUsername("coordinador");
			u.setPassword(encoder.encode("admin123"));
			u.setNombre("Administrador");
			u.setApellido("Sistema");
			u.setEmail("admin@sistema.edu");
			u.setRol("COORDINADOR");
			u.setEstado("ACTIVO");
			repo.save(u);
			System.out.println(">>> Coordinador creado: admin123");
		}
	}
}