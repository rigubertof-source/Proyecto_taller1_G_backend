package com.ProyectoTaller1.ProyectoTaller2026.model;



import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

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
@Table(name = "ejemplares")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class EjemplaresModel {
	@Id
	private int codinv;
	private int estado;
	private int disponible;
	
	@OneToMany(mappedBy = "ejemplar", fetch = FetchType.LAZY)
	@JsonIgnore
	private List<DprestamoModel> detallesPrestamo;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "per_resp", referencedColumnName = "login", nullable = false)
	@JsonIgnore
	private UsuarioModel PerResp;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "per_anula", referencedColumnName = "login", nullable = true)
	@JsonIgnore
	private UsuarioModel perAnula;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "codt", nullable = false)
	private TextosModel texto;
}
