package com.ProyectoTaller1.ProyectoTaller2026.service;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.ProyectoTaller1.ProyectoTaller2026.model.TiposModel;
import com.ProyectoTaller1.ProyectoTaller2026.repository.TiposRepo;

@Service
public class TiposService {
	 @Autowired
	    private TiposRepo tiposRepo;

	    public Optional<TiposModel> getTipo(int codtipo) {
	        return tiposRepo.findById(codtipo);
	    }

	    public List<TiposModel> listarTiposPorNombre(String bus) {
	        if (bus == null || bus.trim().isEmpty()) {
	            return Collections.emptyList();
	        }
	        return tiposRepo.listaDeTiposQuery(bus.trim());
	    }

	    public List<TiposModel> getTiposEstado(int xestado) {
	        return tiposRepo.listaDeTiposXestado(xestado);
	    }

	    public List<TiposModel> listaDeTipos() {
	        return tiposRepo.findAll();
	    }

	    public ResponseEntity<String> addTipo(TiposModel tipo) {
	        if (tiposRepo.existsByNombreIgnoreCase(tipo.getNombre().trim())) {
	            return ResponseEntity.status(HttpStatus.CONFLICT)
	                    .body("Ya existe un tipo con ese nombre.");
	        }
	        tipo.setNombre(tipo.getNombre().trim());
	        tiposRepo.save(tipo);
	        return ResponseEntity.ok("Tipo se adiciono correctamente.");
	    }

	    public ResponseEntity<String> updateTipo(TiposModel tipo) {
	        String nombre = tipo.getNombre().trim();

	        Optional<TiposModel> existing = tiposRepo.findById(tipo.getCodtipo());
	        if (existing.isEmpty()) {
	            return ResponseEntity.status(HttpStatus.NOT_FOUND)
	                    .body("El tipo no existe.");
	        }

	        TiposModel toUpdate = existing.get();
	        boolean cambioNombre = !toUpdate.getNombre().equalsIgnoreCase(nombre);
	        boolean cambioEstado = toUpdate.getEstado() != tipo.getEstado();
	        boolean cambioSw = toUpdate.getSw() != tipo.getSw();

	        if (cambioNombre && tiposRepo.existsByNombreIgnoreCase(nombre)) {
	            return ResponseEntity.status(HttpStatus.CONFLICT)
	                    .body("Ya existe un tipo con ese nombre.");
	        }

	        toUpdate.setNombre(nombre);
	        toUpdate.setEstado(tipo.getEstado());
	        toUpdate.setSw(tipo.getSw());
	        tiposRepo.save(toUpdate);

	        if (cambioEstado && !cambioNombre && !cambioSw) {
	            String accion = (tipo.getEstado() == 1) ? "habilitó" : "inhabilitó";
	            return ResponseEntity.ok("Tipo se " + accion + " correctamente.");
	        }
	        return ResponseEntity.ok("Tipo se modifico correctamente.");
	    }
}
