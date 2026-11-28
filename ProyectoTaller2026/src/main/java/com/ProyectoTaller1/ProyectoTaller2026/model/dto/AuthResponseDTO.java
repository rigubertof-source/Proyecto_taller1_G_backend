package com.ProyectoTaller1.ProyectoTaller2026.model.dto;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

@Getter
@AllArgsConstructor
@Builder
public class AuthResponseDTO {
    private String username;
    private String nombre;
    private String foto;
    private String message;
    private String jwt;
    private Integer codper;
    private String fecha;
    private boolean status;
    
}