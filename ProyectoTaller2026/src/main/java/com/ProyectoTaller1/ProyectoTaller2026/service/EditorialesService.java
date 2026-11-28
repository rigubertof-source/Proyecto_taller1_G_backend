package com.ProyectoTaller1.ProyectoTaller2026.service;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.ProyectoTaller1.ProyectoTaller2026.model.EditorialesModel;
import com.ProyectoTaller1.ProyectoTaller2026.repository.EditorialesRepo;

@Service
public class EditorialesService {
	 @Autowired
	    private EditorialesRepo editorialesRepo;

	    public Optional<EditorialesModel> getEditorial(int code) {
	        return editorialesRepo.findById(code);
	    }

	    public List<EditorialesModel> listarEditorialesPorNombre(String bus) {
	        if (bus == null || bus.trim().isEmpty()) {
	            return Collections.emptyList();
	        }
	        return editorialesRepo.listaDeEditorialesQuery(bus.trim());
	    }

	    public List<EditorialesModel> getEditorialesEstado(int xestado) {
	        return editorialesRepo.listaDeEditorialesXestado(xestado);
	    }

	    public List<EditorialesModel> listaDeEditoriales() {
	        return editorialesRepo.findAll();
	    }

	    public ResponseEntity<String> addEditorial(EditorialesModel editorial) {
	        if (editorialesRepo.existsByNombreIgnoreCase(editorial.getNombre().trim())) {
	            return ResponseEntity.status(HttpStatus.CONFLICT)
	                    .body("Ya existe una editorial con ese nombre.");
	        }
	        editorial.setNombre(editorial.getNombre().trim());
	        editorialesRepo.save(editorial);
	        return ResponseEntity.ok("Editorial se adiciono correctamente.");
	    }

	    public ResponseEntity<String> updateEditorial(EditorialesModel editorial) {
	        String nombre = editorial.getNombre().trim();

	        Optional<EditorialesModel> existing = editorialesRepo.findById(editorial.getCode());
	        if (existing.isEmpty()) {
	            return ResponseEntity.status(HttpStatus.NOT_FOUND)
	                    .body("La editorial ya existe.");
	        }

	        EditorialesModel toUpdate = existing.get();
	        boolean cambioNombre = !toUpdate.getNombre().equalsIgnoreCase(nombre);
	        boolean cambioEstado = toUpdate.getEstado() != editorial.getEstado();

	        if (cambioNombre && editorialesRepo.existsByNombreIgnoreCase(nombre)) {
	            return ResponseEntity.status(HttpStatus.CONFLICT)
	                    .body("Ya existe una editorial con ese nombre.");
	        }

	        toUpdate.setNombre(nombre);
	        toUpdate.setEstado(editorial.getEstado());
	        editorialesRepo.save(toUpdate);

	        if (cambioEstado && !cambioNombre) {
	            String accion = (editorial.getEstado() == 1) ? "habilitó" : "inhabilitó";
	            return ResponseEntity.ok("Editorial se " + accion + " correctamente.");
	        }
	        return ResponseEntity.ok("Editorial se modifico correctamente.");
	    }
}
