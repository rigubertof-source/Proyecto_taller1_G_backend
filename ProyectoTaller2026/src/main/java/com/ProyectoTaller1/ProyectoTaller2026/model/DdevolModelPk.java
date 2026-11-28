package com.ProyectoTaller1.ProyectoTaller2026.model;

import java.io.Serializable;
import java.util.Objects;

import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.Setter;

@Embeddable
@Getter
@Setter
public class DdevolModelPk implements Serializable {
    private int codd;
    private int codinv;

    @Override
    public int hashCode() { return Objects.hash(codd, codinv); }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        DdevolModelPk o = (DdevolModelPk) obj;
        return codd == o.codd && codinv == o.codinv;
    }
}