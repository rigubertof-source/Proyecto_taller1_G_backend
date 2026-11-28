package com.ProyectoTaller1.ProyectoTaller2026.model;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "mdevol")
public class MdevolModel {
	@Id
	private int codd;
	private LocalDate fecha;
	private int estado;
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "login", referencedColumnName = "login", nullable = false)
	@JsonIgnore
	private UsuarioModel usuario;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "codp", referencedColumnName = "codp", nullable = false)
	private MprestamoModel mprestamo;
}
