package com.example.demo.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "carreras")
public class Carrera {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@NotBlank(message = "El codigo es obligatorio")
	@Column(unique = true, nullable = false, length = 10)
	private String codigo;

	@NotBlank(message = "El nombre es obligatorio")
	@Column(unique = true, nullable = false)
	private String nombre;

	@Column
	private String descripcion;

	@NotNull(message = "El total de ciclos es obligatorio")
	@Min(value = 1, message = "Minimo 1 ciclo")
	@Max(value = 10, message = "Maximo 10 ciclos")
	@Column(nullable = false)
	private Integer totalCiclos = 10;

	@Column(nullable = false)
	private String estado = "ACTIVO";

	public Carrera() {
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getCodigo() {
		return codigo;
	}

	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public Integer getTotalCiclos() {
		return totalCiclos;
	}

	public void setTotalCiclos(Integer totalCiclos) {
		this.totalCiclos = totalCiclos;
	}

	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}
}
