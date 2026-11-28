package com.ProyectoTaller1.ProyectoTaller2026.controller;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.ProyectoTaller1.ProyectoTaller2026.model.AutoresModel;
import com.ProyectoTaller1.ProyectoTaller2026.service.AutoresService;

@RestController
public class AutoresController {
	 @Autowired
	    public AutoresService autoreser;

	    @GetMapping("/autores")
	    public List<AutoresModel> listaDeAutores() {
	        return autoreser.listaDeAutores();
	    }

	    @GetMapping("/autoresNom/{bus}")
	    public List<AutoresModel> listaDeAutoresNombre(@PathVariable String bus) {
	        return autoreser.listarAutoresPorNombre(bus);
	    }

	    @GetMapping("/autoresPorEstado/{xestado}")
	    public List<AutoresModel> getAutoresEstado(@PathVariable int xestado) {
	        return autoreser.getAutoresEstado(xestado);
	    }

	    @GetMapping("/autores/{coda}")
	    public Optional<AutoresModel> getAutor(@PathVariable("coda") int coda) {
	        return autoreser.getAutor(coda);
	    }

	    @PostMapping("/autores")
	    public ResponseEntity<String> addAutor(@RequestBody AutoresModel autor) {
	        return autoreser.addAutor(autor);
	    }

	    @PutMapping("/autores")
	    public ResponseEntity<String> updateAutor(@RequestBody AutoresModel autor) {
	        return autoreser.updateAutor(autor);
	    }
}
