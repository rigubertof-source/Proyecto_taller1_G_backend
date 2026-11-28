package com.ProyectoTaller1.ProyectoTaller2026.model;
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
@Table(name = "escriben")
public class EscribenModel {
	@EmbeddedId
    private EscribenModelPk id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("coda")
    @JoinColumn(name = "coda")
    private AutoresModel autor;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("codt")
    @JoinColumn(name = "codt")
    private TextosModel texto;
}
