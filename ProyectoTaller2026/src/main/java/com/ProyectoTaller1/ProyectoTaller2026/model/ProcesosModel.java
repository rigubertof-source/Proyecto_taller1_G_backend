package com.ProyectoTaller1.ProyectoTaller2026.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name="procesos")
public class ProcesosModel {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer codp;
	private String nombre;
	private String enlace;
	private int estado;
	@ManyToMany(mappedBy = "procesos")
	@JsonIgnore
	private List<MenusModel> menus;
}
