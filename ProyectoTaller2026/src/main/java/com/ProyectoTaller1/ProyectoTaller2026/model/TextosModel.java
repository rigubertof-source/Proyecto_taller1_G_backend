package com.ProyectoTaller1.ProyectoTaller2026.model;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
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
@Table(name = "textos")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class TextosModel {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
    private int codt;
    private String titulo;
    private String resumen;
    private String isbn;
    private Integer edicion;
    private LocalDate fechapub;
    private Integer estado;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "coda", nullable = false)
    private AreasModel area;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "code", nullable = false)
    private EditorialesModel editorial;
    
    @OneToMany(mappedBy = "texto", fetch = FetchType.LAZY)
    @JsonIgnore
    private List<EjemplaresModel> ejemplares;
    
    @OneToMany(mappedBy = "texto", fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore // Ojo aquí
    private List<EscribenModel> autoresEscritos;

    // Para Tipos:
    @OneToMany(mappedBy = "texto", fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    private List<TipotexModel> tiposTextos;
    
    @JsonProperty("autores")
    public List<AutoresModel> getAutoresList() {
        if (autoresEscritos == null) {
            return null;
        }
        return autoresEscritos.stream()
                .map(EscribenModel::getAutor)
                .collect(Collectors.toList());
    }
    @JsonProperty("tipos")
    public List<TiposModel> getTiposList() {
        if (tiposTextos == null) {
            return null;
        }
        return tiposTextos.stream()
                .map(TipotexModel::getTipo)
                .collect(Collectors.toList());
    }
 // Agrega esto en TextosModel.java
    @JsonProperty("autores")
    public void setAutoresList(List<AutoresModel> autores) {
        if (this.autoresEscritos == null) {
            this.autoresEscritos = new java.util.ArrayList<>();
        }
        this.autoresEscritos.clear();
        if (autores != null) {
            for (AutoresModel autor : autores) {
                EscribenModel escriben = new EscribenModel();
                escriben.setAutor(autor);
                escriben.setTexto(this); // Vinculamos el texto
                this.autoresEscritos.add(escriben);
            }
        }
    }

    @JsonProperty("tipos")
    public void setTiposList(List<TiposModel> tipos) {
        if (this.tiposTextos == null) {
            this.tiposTextos = new java.util.ArrayList<>();
        }
        this.tiposTextos.clear();
        if (tipos != null) {
            for (TiposModel tipo : tipos) {
                TipotexModel tipotex = new TipotexModel();
                tipotex.setTipo(tipo);
                tipotex.setTexto(this); // Vinculamos el texto
                this.tiposTextos.add(tipotex);
            }
        }
    }
}
