package com.ProyectoTaller1.ProyectoTaller2026.model;

import java.io.Serializable;
import java.util.Objects;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TipoTexModelPk implements Serializable {
	private int codt;
    private int codtipo;
    
    
	@Override
	public int hashCode() {
		return Objects.hash(Integer.valueOf(codt), Integer.valueOf(codtipo));
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		TipoTexModelPk other = (TipoTexModelPk) obj;
		return codt == other.codt && codtipo == other.codtipo;
	}
	
    
}
