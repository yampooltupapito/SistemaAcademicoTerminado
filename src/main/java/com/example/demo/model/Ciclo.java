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
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "ciclos")
public class Ciclo {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@NotNull(message = "El numero de ciclo es obligatorio")
	@Min(value = 1, message = "El ciclo minimo es 1")
	@Max(value = 10, message = "El ciclo maximo es 10")
	@Column(nullable = false)
	private Integer numeroCiclo;

	@NotNull(message = "Debe seleccionar una carrera")
	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "carrera_id", nullable = false)
	private Carrera carrera;

	public Ciclo() {
	}

	public String getNombreRomano() {
		String[] r = { "", "I", "II", "III", "IV", "V", "VI", "VII", "VIII", "IX", "X" };
		if (numeroCiclo != null && numeroCiclo >= 1 && numeroCiclo <= 10)
			return "Ciclo " + r[numeroCiclo];
		return "Ciclo " + numeroCiclo;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Integer getNumeroCiclo() {
		return numeroCiclo;
	}

	public void setNumeroCiclo(Integer numeroCiclo) {
		this.numeroCiclo = numeroCiclo;
	}

	public Carrera getCarrera() {
		return carrera;
	}

	public void setCarrera(Carrera carrera) {
		this.carrera = carrera;
	}
}