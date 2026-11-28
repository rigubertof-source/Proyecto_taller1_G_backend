package com.ProyectoTaller1.ProyectoTaller2026.model.dto;

import java.time.LocalDate;
import java.util.List;

public record PrestamoRequest(LocalDate fecha, LocalDate fini, LocalDate ffin,
                              int tipopres, int ci, List<Integer> codinvs, String login) {
	
}
