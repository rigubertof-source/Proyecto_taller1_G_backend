package com.ProyectoTaller1.ProyectoTaller2026.model.dto;

import java.util.List;

public record DevolucionRequest(int codp, List<Integer> codinvs, String login) {}
