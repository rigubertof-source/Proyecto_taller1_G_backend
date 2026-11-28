package com.ProyectoTaller1.ProyectoTaller2026.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name="menus")
public class MenusModel {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer codm;
	private String nombre;
	private int estado;
	
	@ManyToMany(mappedBy = "menus")
	@JsonIgnore
	private List<RolesModel> roles;
	
	@ManyToMany
    @JoinTable(
        name = "mepro",
        joinColumns = @JoinColumn(name = "codm"),
        inverseJoinColumns = @JoinColumn(name = "codp")
    )
    private List<ProcesosModel> procesos;
}
