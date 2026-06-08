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
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "estudiantes")
public class Estudiante {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@NotBlank(message = "El nombre es obligatorio")
	@Column(nullable = false)
	private String nombre;

	@NotBlank(message = "El apellido es obligatorio")
	@Column(nullable = false)
	private String apellido;

	@NotBlank(message = "El DNI es obligatorio")
	@Column(unique = true, nullable = false, length = 8)
	private String dni;

	@NotBlank(message = "El email es obligatorio")
	@Email(message = "Email no valido")
	@Column(unique = true, nullable = false)
	private String email;

	@Column
	private String telefono;

	@NotNull(message = "Debe seleccionar una carrera")
	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "carrera_id", nullable = false)
	private Carrera carrera;

	@Column(nullable = false)
	private Integer cicloActual = 1;

	@Column(nullable = false)
	private String estado = "ACTIVO";

	public Estudiante() {
	}

	public String getNombreCompleto() {
		return nombre + " " + apellido;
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

	public String getApellido() {
		return apellido;
	}

	public void setApellido(String apellido) {
		this.apellido = apellido;
	}

	public String getDni() {
		return dni;
	}

	public void setDni(String dni) {
		this.dni = dni;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getTelefono() {
		return telefono;
	}

	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}

	public Carrera getCarrera() {
		return carrera;
	}

	public void setCarrera(Carrera carrera) {
		this.carrera = carrera;
	}

	public Integer getCicloActual() {
		return cicloActual;
	}

	public void setCicloActual(Integer cicloActual) {
		this.cicloActual = cicloActual;
	}

	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}
}