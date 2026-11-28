package com.ProyectoTaller1.ProyectoTaller2026.model;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name="datos")
public class DatosModel {
	@Id
	private int ci;
	@OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(
        name = "codper",
        referencedColumnName = "codper",
        nullable = false,
        unique = true
    )
	@JsonIgnore 
    private PersonasModel persona;
}
