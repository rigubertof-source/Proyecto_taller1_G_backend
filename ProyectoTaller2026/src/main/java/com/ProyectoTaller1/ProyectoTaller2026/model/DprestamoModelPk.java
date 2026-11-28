package com.ProyectoTaller1.ProyectoTaller2026.model;

import java.io.Serializable;
import java.util.Objects;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DprestamoModelPk implements Serializable {
	private int codp;
    private int codinv;
	
	@Override
	public int hashCode() {
		return Objects.hash(Integer.valueOf(codinv), Integer.valueOf(codp));
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		DprestamoModelPk other = (DprestamoModelPk) obj;
		return codinv == other.codinv && codp == other.codp;
	}
    
}
