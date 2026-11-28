package com.ProyectoTaller1.ProyectoTaller2026.service;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.Objects;

import com.ProyectoTaller1.ProyectoTaller2026.model.AreasModel;
import com.ProyectoTaller1.ProyectoTaller2026.repository.AreasRepo;

@Service
public class AreasService {
	@Autowired
	private AreasRepo areasRepo;

	public Optional<AreasModel> getArea(int coda) {
		return areasRepo.findById(coda);
	}

	public List<AreasModel> listarAreaspornombre(String bus) {
		if (bus == null || bus.trim().isEmpty()) {
			return Collections.emptyList();
		}
		return areasRepo.listaDeAreasQuery(bus.trim());
	}

	public List<AreasModel> getAreasEstado(int xestado) {
		return areasRepo.listaDeAreasXestado(xestado);
	}

	public ResponseEntity<String> addArea(AreasModel area) {

		if (areasRepo.existsByNombreIgnoreCase(area.getNombre().trim())) {
	        return ResponseEntity
	                .status(HttpStatus.CONFLICT)
	                .body("Ya existe un area con ese nombre.");
	    }
		
		areasRepo.save(area);
		return ResponseEntity
        .ok("Se adiciono el area exitosamente.");
	}

	public ResponseEntity<String> updateArea(AreasModel area) {
	    String nombre = area.getNombre().trim();
	    Optional<AreasModel> existingArea = areasRepo.findById(area.getCoda());
	    if (existingArea.isEmpty()) {
	        return ResponseEntity
	                .status(HttpStatus.NOT_FOUND)
	                .body("El area no existe");
	    }
	    AreasModel areaToUpdate = existingArea.get();
	    boolean cambioNombre = !areaToUpdate.getNombre().equalsIgnoreCase(nombre);
	    boolean cambioEstado = !Objects.equals(areaToUpdate.getEstado(), area.getEstado());

	    if (cambioNombre && areasRepo.existsByNombreIgnoreCase(nombre)) {
	        return ResponseEntity
	                .status(HttpStatus.CONFLICT)
	                .body("Ya existe el area con ese nombre.");
	    }
	    areaToUpdate.setNombre(nombre);
	    areaToUpdate.setEstado(area.getEstado());
	    areasRepo.save(areaToUpdate);
	    if (cambioEstado && !cambioNombre) {
	        String accion = (area.getEstado() == 1) ? "habilitó" : "inhabilitó";
	        return ResponseEntity.ok("Area se " + accion + " correctamente.");
	    }
	    return ResponseEntity.ok("Area se modifico correctamente.");
	}
	public List<AreasModel> listaDeAreas() {
		return areasRepo.findAll();
	}
}
