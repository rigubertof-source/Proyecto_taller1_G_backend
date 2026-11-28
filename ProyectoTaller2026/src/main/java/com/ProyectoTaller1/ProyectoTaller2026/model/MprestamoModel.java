package com.ProyectoTaller1.ProyectoTaller2026.model;

import java.time.LocalDate;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "mprestamo")
public class MprestamoModel {
	@Id
	private int codp;
	private LocalDate fecha;
	private LocalDate fini;
	private LocalDate ffin;
	private int tipopres;
	private int estado;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "ci", referencedColumnName = "ci", nullable = false)
	private DatosModel datos; 
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "login", referencedColumnName = "login", nullable = false)
	@JsonIgnore
	private UsuarioModel usuario;
	
	@OneToMany(mappedBy = "mprestamo", fetch = FetchType.LAZY)
	@JsonIgnore
	private List<MdevolModel> devoluciones;
	
	@OneToMany(mappedBy = "mprestamo", fetch = FetchType.LAZY)
	private List<DprestamoModel> detallesPrestamo;
}
