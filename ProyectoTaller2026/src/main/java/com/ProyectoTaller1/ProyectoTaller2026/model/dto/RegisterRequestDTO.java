package com.ProyectoTaller1.ProyectoTaller2026.model.dto;


import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RegisterRequestDTO {

    @NotBlank(message = "El nombre de usuario es obligatorio.")
    private String login;

    @NotBlank(message = "La contraseña es obligatoria.")
    private String passwd;
    @NotBlank(message = "codper es obligatorio.")
    private int codper;
  

}
