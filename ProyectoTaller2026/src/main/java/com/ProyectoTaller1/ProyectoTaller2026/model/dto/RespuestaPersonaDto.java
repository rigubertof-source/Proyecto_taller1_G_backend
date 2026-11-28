package com.ProyectoTaller1.ProyectoTaller2026.model.dto;

import com.ProyectoTaller1.ProyectoTaller2026.model.PersonasModel;

public class RespuestaPersonaDto {
    private String mensaje;
    private PersonasModel persona;

    public RespuestaPersonaDto(String mensaje, PersonasModel persona) {
        this.mensaje = mensaje;
        this.persona = persona;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    public PersonasModel getPersona() {
        return persona;
    }

    public void setPersona(PersonasModel persona) {
        this.persona = persona;
    }
}
