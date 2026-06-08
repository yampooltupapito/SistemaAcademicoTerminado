package com.example.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}

	@Bean
	public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
		return config.getAuthenticationManager();
	}

	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

		http.authorizeHttpRequests(auth -> auth.requestMatchers("/css/**", "/js/**", "/images/**", "/webjars/**")
				.permitAll().requestMatchers("/login", "/acceso-denegado").permitAll()

				.requestMatchers("/usuarios/**").hasRole("COORDINADOR").requestMatchers("/carreras/**")
				.hasRole("COORDINADOR").requestMatchers("/ciclos/**").hasRole("COORDINADOR")
				.requestMatchers("/cursos/**").hasRole("COORDINADOR").requestMatchers("/periodos/**")
				.hasRole("COORDINADOR").requestMatchers("/aulas/**").hasRole("COORDINADOR")
				.requestMatchers("/secciones/nuevo", "/secciones/guardar", "/secciones/editar/**",
						"/secciones/eliminar/**")
				.hasRole("COORDINADOR")
				.requestMatchers("/docentes/nuevo", "/docentes/guardar", "/docentes/editar/**", "/docentes/eliminar/**")
				.hasRole("COORDINADOR")
				.requestMatchers("/estudiantes/nuevo", "/estudiantes/guardar", "/estudiantes/editar/**",
						"/estudiantes/eliminar/**")
				.hasRole("COORDINADOR")
				.requestMatchers("/matriculas/nuevo", "/matriculas/guardar", "/matriculas/eliminar/**",
						"/matriculas/retirar/**")
				.hasRole("COORDINADOR")

				.requestMatchers("/secciones", "/secciones/").hasAnyRole("COORDINADOR", "DOCENTE")
				.requestMatchers("/docentes", "/docentes/").hasAnyRole("COORDINADOR", "DOCENTE")
				.requestMatchers("/estudiantes", "/estudiantes/").hasAnyRole("COORDINADOR", "DOCENTE")
				.requestMatchers("/matriculas", "/matriculas/").hasAnyRole("COORDINADOR", "DOCENTE")

				.requestMatchers("/mi-horario").hasAnyRole("DOCENTE", "ESTUDIANTE").requestMatchers("/mis-estudiantes")
				.hasRole("DOCENTE").requestMatchers("/mis-matriculas").hasRole("ESTUDIANTE")

				.anyRequest().authenticated())
				.formLogin(form -> form.loginPage("/login").loginProcessingUrl("/login").usernameParameter("username")
						.passwordParameter("password").defaultSuccessUrl("/", true).failureUrl("/login?error=true")
						.permitAll())
				.logout(logout -> logout
					
						.logoutUrl("/logout").logoutSuccessUrl("/login?logout=true").invalidateHttpSession(true)
						.deleteCookies("JSESSIONID").clearAuthentication(true).permitAll())
				.exceptionHandling(ex -> ex.accessDeniedPage("/acceso-denegado"));

		return http.build();
	}
}