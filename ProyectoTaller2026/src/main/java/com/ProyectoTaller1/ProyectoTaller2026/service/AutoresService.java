package com.ProyectoTaller1.ProyectoTaller2026.service;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.ProyectoTaller1.ProyectoTaller2026.model.AutoresModel;
import com.ProyectoTaller1.ProyectoTaller2026.repository.AutoresRepo;

import jakarta.transaction.Transactional;
@Service
public class AutoresService {
	 @Autowired
	    private AutoresRepo autoresRepo;

	    public Optional<AutoresModel> getAutor(int coda) {
	        return autoresRepo.findById(coda);
	    }

	    public List<AutoresModel> listarAutoresPorNombre(String bus) {
	        if (bus == null || bus.trim().isEmpty()) {
	            return Collections.emptyList();
	        }
	        return autoresRepo.listaDeAutoresQuery(bus.trim());
	    }

	    public List<AutoresModel> getAutoresEstado(int xestado) {
	        return autoresRepo.listaDeAutoresXestado(xestado);
	    }

	    public List<AutoresModel> listaDeAutores() {
	        return autoresRepo.findAll();
	    }

	    public ResponseEntity<String> addAutor(AutoresModel autor) {
	        String nombre = autor.getNombre() != null ? autor.getNombre().trim() : "";
	        String ap = autor.getAp() != null ? autor.getAp().trim() : "";
	        String am = autor.getAm() != null ? autor.getAm().trim() : "";

	        if (autoresRepo.existsByNombreIgnoreCaseAndApIgnoreCaseAndAmIgnoreCase(nombre, ap, am)) {
	            return ResponseEntity.status(HttpStatus.CONFLICT)
	                    .body("Ya existe un autor con ese nombre.");
	        }

	        autor.setNombre(nombre);
	        autor.setAp(ap);
	        autor.setAm(am);
	        autoresRepo.save(autor);
	        return ResponseEntity.ok("Autor se adiciono correctamente.");
	    }

	    @Transactional
	    public ResponseEntity<String> updateAutor(AutoresModel autor) {
	        AutoresModel a = autoresRepo.findById(autor.getCoda())
	                .orElseThrow(() -> new RuntimeException(
	                        "No se encontró el autor con ID: " + autor.getCoda()));

	        String nombre = normalizar(autor.getNombre());
	        String ap     = normalizar(autor.getAp());
	        String am     = normalizar(autor.getAm());

	        if (autoresRepo.existeOtroAutor(nombre, ap, am, autor.getCoda())) {
	            return ResponseEntity.status(HttpStatus.CONFLICT)
	                    .body("Ya existe un autor con ese nombre.");
	        }

	        boolean cambioEstado = a.getEstado() != autor.getEstado();

	        a.setNombre(nombre);
	        a.setAp(ap);
	        a.setAm(am);
	        a.setGenero(autor.getGenero());
	        a.setEstado(autor.getEstado());

	        autoresRepo.save(a);

	        if (cambioEstado) {
	            String accion = (autor.getEstado() == 1) ? "habilitó" : "inhabilitó";
	            return ResponseEntity.ok("Autor se " + accion + " correctamente.");
	        }
	        return ResponseEntity.ok("Autor se modifico correctamente.");
	    }

	    private String normalizar(String s) {
	        return s == null ? "" : s.trim();
	    }
}
