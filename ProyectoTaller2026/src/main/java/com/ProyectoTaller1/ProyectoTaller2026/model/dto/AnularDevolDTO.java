package com.ProyectoTaller1.ProyectoTaller2026.model.dto;

import java.time.LocalDate;

public record AnularDevolDTO(int codd, LocalDate fecha, int estado, int codp, int ci,
                             String nombre, String ap, String am) {
	
}
