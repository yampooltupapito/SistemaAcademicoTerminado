package com.example.demo.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "matriculas")
public class Matricula {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@NotNull(message = "Debe seleccionar un estudiante")
	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "estudiante_id", nullable = false)
	private Estudiante estudiante;

	@NotNull(message = "Debe seleccionar una seccion")
	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "seccion_id", nullable = false)
	private Seccion seccion;

	@Column(nullable = false)
	private LocalDate fechaMatricula;

	@Column(nullable = false)
	private String estado = "MATRICULADO";

	public Matricula() {
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Estudiante getEstudiante() {
		return estudiante;
	}

	public void setEstudiante(Estudiante estudiante) {
		this.estudiante = estudiante;
	}

	public Seccion getSeccion() {
		return seccion;
	}

	public void setSeccion(Seccion seccion) {
		this.seccion = seccion;
	}

	public LocalDate getFechaMatricula() {
		return fechaMatricula;
	}

	public void setFechaMatricula(LocalDate f) {
		this.fechaMatricula = f;
	}

	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}
}
