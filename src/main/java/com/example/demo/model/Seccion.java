package com.example.demo.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "secciones")
public class Seccion {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@NotBlank(message = "El nombre de la seccion es obligatorio")
	@Column(nullable = false, length = 5)
	private String nombre;

	@NotNull(message = "Debe seleccionar un curso")
	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "curso_id", nullable = false)
	private Curso curso;

	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "docente_id")
	private Docente docente;

	@NotNull(message = "Debe seleccionar un periodo")
	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "periodo_id", nullable = false)
	private Periodo periodo;

	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "aula_id")
	private Aula aula;

	@Column(nullable = false)
	private Integer cupoMaximo = 30;

	@Column(nullable = false)
	private Integer cupoOcupado = 0;

	public Seccion() {
	}

	public boolean tieneCupo() {
		return cupoOcupado < cupoMaximo;
	}

	public Integer getCupoDisponible() {
		return cupoMaximo - cupoOcupado;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public Curso getCurso() {
		return curso;
	}

	public void setCurso(Curso curso) {
		this.curso = curso;
	}

	public Docente getDocente() {
		return docente;
	}

	public void setDocente(Docente docente) {
		this.docente = docente;
	}

	public Periodo getPeriodo() {
		return periodo;
	}

	public void setPeriodo(Periodo periodo) {
		this.periodo = periodo;
	}

	public Aula getAula() {
		return aula;
	}

	public void setAula(Aula aula) {
		this.aula = aula;
	}

	public Integer getCupoMaximo() {
		return cupoMaximo;
	}

	public void setCupoMaximo(Integer cupoMaximo) {
		this.cupoMaximo = cupoMaximo;
	}

	public Integer getCupoOcupado() {
		return cupoOcupado;
	}

	public void setCupoOcupado(Integer cupoOcupado) {
		this.cupoOcupado = cupoOcupado;
	}
}