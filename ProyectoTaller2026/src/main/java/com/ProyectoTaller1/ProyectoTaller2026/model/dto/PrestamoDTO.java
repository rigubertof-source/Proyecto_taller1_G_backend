package com.ProyectoTaller1.ProyectoTaller2026.model.dto;

import java.time.LocalDate;

public record PrestamoDTO(int codp, LocalDate fecha, LocalDate fini, LocalDate ffin,
                          int tipopres, int estado, int ci,
                          String nombre, String ap, String am) {}