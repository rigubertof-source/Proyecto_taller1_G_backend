package com.ProyectoTaller1.ProyectoTaller2026.model;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "telefonos")
public class TelefonoModel {
	@EmbeddedId
    private TelefonoModelPK id;
	
	@ManyToOne(fetch = FetchType.LAZY)
    @MapsId("codper")
    @JoinColumn(name = "codper")
	@JsonIgnore
    private PersonasModel persona;
}
