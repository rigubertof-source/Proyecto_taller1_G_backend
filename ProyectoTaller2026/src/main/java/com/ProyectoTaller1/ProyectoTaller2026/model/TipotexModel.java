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
@Table(name = "tipotex")
public class TipotexModel {
	@EmbeddedId
    private TipoTexModelPk id;
    private String docum;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("codt")
    @JoinColumn(name = "codt")
    @JsonIgnore
    private TextosModel texto;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("codtipo")
    @JoinColumn(name = "codtipo")
    @JsonIgnore
    private TiposModel tipo;
}
