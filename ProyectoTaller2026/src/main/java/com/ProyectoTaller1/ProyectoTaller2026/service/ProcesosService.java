package com.ProyectoTaller1.ProyectoTaller2026.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.ProyectoTaller1.ProyectoTaller2026.model.ProcesosModel;
import com.ProyectoTaller1.ProyectoTaller2026.repository.ProcesosRepo;

import io.jsonwebtoken.lang.Collections;


@Service
public class ProcesosService {
	@Autowired
	private ProcesosRepo proceRepo;

	public Optional<ProcesosModel> getProceso(int codp) {
		return proceRepo.findById(codp);

	}
	public List<ProcesosModel> listarProcesosPorNombre(String bus) {
        if (bus == null || bus.trim().isEmpty()) {
            return Collections.emptyList();
        }
        return proceRepo.listaDeProcesosQuery(bus.trim());
    }
	public List<ProcesosModel> getProcesosEstado(int xestado) {
        return proceRepo.listaDeProcesosXestado(xestado);
    }
	public ResponseEntity<String> addProceso(ProcesosModel proceso) {
        if (proceRepo.existsByNombreIgnoreCase(proceso.getNombre().trim())) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body("Ya existe un proceso con ese nombre.");
        }
        proceso.setNombre(proceso.getNombre().trim());
        proceRepo.save(proceso);
        return ResponseEntity.ok("Proceso se adicionó correctamente.");
    }

    public ResponseEntity<String> updateProceso(ProcesosModel proceso) {
        String nombre = proceso.getNombre().trim();

        Optional<ProcesosModel> existing = proceRepo.findById(proceso.getCodp());
        if (existing.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("El proceso no existe.");
        }

        ProcesosModel toUpdate = existing.get();
        boolean cambioNombre = !toUpdate.getNombre().equalsIgnoreCase(nombre);
        boolean cambioEstado = toUpdate.getEstado() != proceso.getEstado();

        if (cambioNombre && proceRepo.existsByNombreIgnoreCase(nombre)) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body("Ya existe un proceso con ese nombre.");
        }

        toUpdate.setNombre(nombre);
        toUpdate.setEnlace(proceso.getEnlace()); // <-- Importante para guardar el enlace
        toUpdate.setEstado(proceso.getEstado());
        proceRepo.save(toUpdate);

        if (cambioEstado && !cambioNombre) {
            String accion = (proceso.getEstado() == 1) ? "habilitó" : "inhabilitó";
            return ResponseEntity.ok("Proceso se " + accion + " correctamente.");
        }
        return ResponseEntity.ok("Proceso se modificó correctamente.");
    }

	

	public List<ProcesosModel> listaDeProceso() {
		return proceRepo.findAll();
	}
}
