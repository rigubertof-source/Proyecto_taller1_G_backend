package com.ProyectoTaller1.ProyectoTaller2026.model;

import java.util.List;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonIgnore;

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
import lombok.AccessLevel;
import lombok.ToString;

@Setter
@Getter
@Entity
@Table(name="roles")
public class RolesModel {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer codr;
	private String nombre;
	private int estado;
	@ManyToMany
	@JoinTable(
	    name = "rolusu",
	    joinColumns = @JoinColumn(name = "codr"),        
	    inverseJoinColumns = @JoinColumn(name = "login") 
	)
	@JsonIgnore
	private Set<UsuarioModel> usuarios;
	
	@ManyToMany
    @JoinTable(
        name = "rolme",
        joinColumns = @JoinColumn(name = "codr"),
        inverseJoinColumns = @JoinColumn(name = "codm")
    )
    private List<MenusModel> menus;
}
