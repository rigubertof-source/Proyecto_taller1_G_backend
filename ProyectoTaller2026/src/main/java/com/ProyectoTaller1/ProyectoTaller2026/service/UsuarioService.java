package com.ProyectoTaller1.ProyectoTaller2026.service;

import java.util.HashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.ProyectoTaller1.ProyectoTaller2026.exception.UsuariosAlreadyExistsException;
import com.ProyectoTaller1.ProyectoTaller2026.model.PersonasModel;
import com.ProyectoTaller1.ProyectoTaller2026.model.RolesModel;
import com.ProyectoTaller1.ProyectoTaller2026.model.UsuarioModel;
import com.ProyectoTaller1.ProyectoTaller2026.repository.PersonasRepo;
import com.ProyectoTaller1.ProyectoTaller2026.repository.RolesRepo;
import com.ProyectoTaller1.ProyectoTaller2026.repository.UsuarioRepo;

import jakarta.transaction.Transactional;

@Service
public class UsuarioService {
	@Autowired
	private UsuarioRepo usuRepo;
	@Autowired
	private PersonasRepo personasRepo;
	@Autowired
	private PasswordEncoder passwordEncoder; 

	public Optional<UsuarioModel> getUsuario(String login) {
		return usuRepo.findById(login);
	}

	public Optional<UsuarioModel> getUsuarioPorPersona(Integer codper) {
		return usuRepo.findByPersonaCodper(codper);
	}
	
	public List<UsuarioModel> listaDeUsuarios() {
		return usuRepo.findAll();
	}

	@Transactional
	public String guardarUsuarioDePersona(Integer codper, UsuarioModel datos) {
		PersonasModel persona = personasRepo.findById(codper)
				.orElseThrow(() -> new NoSuchElementException("LA PERSONA NO EXISTE!!"));

		Optional<UsuarioModel> existente = usuRepo.findByPersonaCodper(codper);

		if (existente.isEmpty()) {
			if (usuRepo.existsByLogin(datos.getLogin())) {
				throw new UsuariosAlreadyExistsException("EL LOGIN YA ESTÁ EN USO!!");
			}
			datos.setPersona(persona);
			datos.setPasswd(passwordEncoder.encode(datos.getPasswd()));
			usuRepo.save(datos);
			return "USUARIO SE ADICIONÓ SATISFACTORIAMENTE.";
		}

		UsuarioModel usuario = existente.get();
		if (datos.getPasswd() != null && !datos.getPasswd().isBlank()) {
			usuario.setPasswd(passwordEncoder.encode(datos.getPasswd()));
		}
		usuario.setEstado(datos.getEstado());
		usuRepo.save(usuario);
		return "USUARIO SE ACTUALIZÓ SATISFACTORIAMENTE.";
	}
	@Autowired
	private RolesRepo rolesRepo;

	@Transactional
	public ResponseEntity<String> asignarRolesAUsuario(String login, List<Integer> codigosRoles) {
	    Optional<UsuarioModel> usuOpt = usuRepo.findByLogin(login);
	    if (usuOpt.isEmpty()) {
	        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("El usuario no existe.");
	    }

	    UsuarioModel usuario = usuOpt.get();
	    Set<RolesModel> rolesAsignados = new HashSet<>(rolesRepo.findAllById(codigosRoles));

	    usuario.setRoles(rolesAsignados);
	    usuRepo.save(usuario);

	    return ResponseEntity.ok("Roles asignados correctamente al usuario.");
	}
}
