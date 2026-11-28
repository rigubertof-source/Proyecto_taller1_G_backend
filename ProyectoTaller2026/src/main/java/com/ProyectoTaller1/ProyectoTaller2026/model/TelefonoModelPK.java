package com.ProyectoTaller1.ProyectoTaller2026.model;

import java.io.Serializable;
import java.util.Objects;

import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.Setter;

@Embeddable
@Getter
@Setter
public class TelefonoModelPK implements Serializable {
	 private Integer codper;
	    private String numero;

	    public TelefonoModelPK() {
	    }

	    public TelefonoModelPK(Integer codper, String numero) {
	        this.codper = codper;
	        this.numero = numero;
	    }

		@Override
		public int hashCode() {
			return Objects.hash(codper, numero);
		}

		@Override
		public boolean equals(Object obj) {
			if (this == obj)
				return true;
			if (obj == null)
				return false;
			if (getClass() != obj.getClass())
				return false;
			TelefonoModelPK other = (TelefonoModelPK) obj;
			return Objects.equals(codper, other.codper) && Objects.equals(numero, other.numero);
		}	    
}
