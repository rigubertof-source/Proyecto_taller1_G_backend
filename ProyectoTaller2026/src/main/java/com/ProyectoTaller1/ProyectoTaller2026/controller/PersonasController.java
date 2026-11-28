package com.ProyectoTaller1.ProyectoTaller2026.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import java.io.IOException;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.ProyectoTaller1.ProyectoTaller2026.model.PersonasModel;
import com.ProyectoTaller1.ProyectoTaller2026.model.dto.RespuestaPersonaDto;
import com.ProyectoTaller1.ProyectoTaller2026.service.PersonasService;

@RestController
public class PersonasController {
	@Autowired
	public PersonasService perser;

	@GetMapping("/personas")
	public List<PersonasModel> listaDePersonas() {
		return perser.listaDePersonas();
	}
	@GetMapping("/personasConUsuario")
	public List<Integer> personasConUsuario() {
	    return perser.codperConUsuario();
	}
	@GetMapping("/personas/{codper}")
	public PersonasModel getPersonas(@PathVariable("codper") int codper) {
		return perser.getPersona(codper);
	}

	@GetMapping("/personasNom/{bus}")
	public List<PersonasModel> listaDeEstudiantesNombre(@PathVariable String bus) {
		return perser.listarPersonaspornombre(bus);
	}

	@GetMapping("/personasPorTipo/{xtipo}")
	public List<PersonasModel> getPersonasEstado(@PathVariable String xtipo) {
		return perser.getPersonasTipo(xtipo);
	}

	@GetMapping("/personasPorEstado/{xestado}")
	public List<PersonasModel> getPersonasTipo(@PathVariable int xestado) {
		return perser.getPersonasEstado(xestado);
	}

	@PostMapping("/personas")
	public ResponseEntity<RespuestaPersonaDto> addPersonas(@RequestBody PersonasModel persona) {
		RespuestaPersonaDto respuesta = perser.addPersona(persona);
		return ResponseEntity.status(HttpStatus.CREATED).body(respuesta);
	}

	@PutMapping("/personas/{codper}")
	public ResponseEntity<RespuestaPersonaDto> updatePersonas(@PathVariable("codper") int codper,
			@RequestBody PersonasModel persona) {
		persona.setCodper(codper); 
		RespuestaPersonaDto respuesta = perser.updatePersona(persona);
		return ResponseEntity.ok(respuesta);
	}

	@PostMapping(value = "/personas/{codper}/foto", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public ResponseEntity<PersonasModel> subirFoto(@PathVariable("codper") int codper,
			@RequestParam("file") MultipartFile file) throws IOException {
		return ResponseEntity.ok(perser.subirFoto(codper, file));
	}
}
