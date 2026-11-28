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
@Table(name = "ddevol")
public class DdevolModel {
    @EmbeddedId
    private DdevolModelPk id;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("codd")
    @JoinColumn(name = "codd")
    @JsonIgnore
    private MdevolModel mdevol;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("codinv")
    @JoinColumn(name = "codinv")
    private EjemplaresModel ejemplar;
}
