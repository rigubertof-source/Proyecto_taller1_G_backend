package com.ProyectoTaller1.ProyectoTaller2026.model;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "dprestamo")
public class DprestamoModel {
	@EmbeddedId
    private DprestamoModelPk id;
	private int estado;
	
	// Relación con MPRESTAMO
    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("codp")
    @JoinColumn(name = "codp")
    @JsonIgnore
    private MprestamoModel mprestamo;

    // Relación con EJEMPLARES
    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("codinv")
    @JoinColumn(name = "codinv")
    private EjemplaresModel ejemplar;
}
