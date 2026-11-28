package com.ProyectoTaller1.ProyectoTaller2026.model.dto;

import java.time.LocalDate;
import java.util.List;

public record DevolPrestamoDTO(int codp, LocalDate fecha, LocalDate fini, LocalDate ffin,
                               int tipopres, int ci, String nombre, String ap, String am,
                               boolean pendiente, List<Integer> codinvs) {}
