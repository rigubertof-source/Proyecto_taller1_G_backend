package com.ProyectoTaller1.ProyectoTaller2026.model;

import java.io.Serializable;
import java.util.Objects;

import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.Setter;

@Embeddable
@Getter
@Setter
public class EscribenModelPk implements Serializable {
	private int coda;
    private int codt;
	@Override
	public int hashCode() {
		return Objects.hash(Integer.valueOf(coda), Integer.valueOf(codt));
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		EscribenModelPk other = (EscribenModelPk) obj;
		return coda == other.coda && codt == other.codt;
	}
    
}
