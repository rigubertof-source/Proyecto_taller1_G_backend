package com.ProyectoTaller1.ProyectoTaller2026.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.ProyectoTaller1.ProyectoTaller2026.model.UsuarioModel;
import com.ProyectoTaller1.ProyectoTaller2026.service.UsuarioService;

@RestController
public class UsuarioController {
	@Autowired
	public UsuarioService ususer;

	@GetMapping("/usuarios")
	public List<UsuarioModel> listaDeusuarios() {
		return ususer.listaDeUsuarios();
	}

	@GetMapping("/usuarios/{login}")
	public Optional<UsuarioModel> getusuarios(@PathVariable("login") String login) {
		return ususer.getUsuario(login);
	}

	@GetMapping("/usuariosper/{codper}/usuario")
	public Optional<UsuarioModel> getUsuarioPorPersona(@PathVariable Integer codper) {
		return ususer.getUsuarioPorPersona(codper);
	}

	@PutMapping("/usuariospers/{codper}/usuario")
	public String guardarUsuarioPersona(@PathVariable Integer codper, @RequestBody UsuarioModel usuario) {
		return ususer.guardarUsuarioDePersona(codper, usuario);
	}
	@PutMapping("/usuarios/{login}/roles")
	public ResponseEntity<String> asignarRolesAUsuario(
	        @PathVariable String login,
	        @RequestBody List<Integer> codigosRoles) {
	    return ususer.asignarRolesAUsuario(login, codigosRoles);
	}
}
