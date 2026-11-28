package com.ProyectoTaller1.ProyectoTaller2026.service;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import com.ProyectoTaller1.ProyectoTaller2026.model.EjemplaresModel;
import com.ProyectoTaller1.ProyectoTaller2026.model.TextosModel;
import com.ProyectoTaller1.ProyectoTaller2026.model.UsuarioModel;
import com.ProyectoTaller1.ProyectoTaller2026.repository.EjemplaresRepo;
import com.ProyectoTaller1.ProyectoTaller2026.repository.TextosRepo;
import com.ProyectoTaller1.ProyectoTaller2026.repository.UsuarioRepo;

import java.net.URI;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;

@Service
public class EjemplaresService {

	@Autowired
	private EjemplaresRepo ejemplaresRepo;
	@Autowired
	private TextosRepo textosRepo;
	@Autowired
	private UsuarioRepo usuarioRepo;
	@Value("${app.ejemplares.dir:uploads/ejemplares}")
	private String dirPdf;

	public List<EjemplaresModel> listarPorTexto(int codt) {
		return ejemplaresRepo.findByTexto_CodtOrderByCodinv(codt);
	}

	public List<Integer> textosConEjemplaresActivos() {
		return ejemplaresRepo.codtConEjemplaresActivos();
	}

	@Transactional
	public ResponseEntity<String> addEjemplar(int codt, int codinv, String login) {
		if (codinv <= 0) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("El Nro. de inventario debe ser mayor a 0.");
		}
		if (ejemplaresRepo.existsById(codinv)) {
			return ResponseEntity.status(HttpStatus.CONFLICT).body("Ya existe un ejemplar con ese Nro. de inventario.");
		}
		Optional<TextosModel> texto = textosRepo.findById(codt);
		if (texto.isEmpty()) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("El texto no existe.");
		}
		Optional<UsuarioModel> usuario = usuarioRepo.findById(login);
		if (usuario.isEmpty()) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("El usuario responsable no existe.");
		}

		EjemplaresModel e = new EjemplaresModel();
		e.setCodinv(codinv);
		e.setEstado(1);
		e.setDisponible(1);
		e.setTexto(texto.get());
		e.setPerResp(usuario.get());
		ejemplaresRepo.save(e);
		return ResponseEntity.ok("Ejemplar se adicionó correctamente.");
	}

	public ResponseEntity<String> cambiarCodinv(int actual, int nuevo) {
		if (nuevo <= 0) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("El Nro. de inventario debe ser mayor a 0.");
		}
		if (actual == nuevo) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body("El Nro. de inventario nuevo es igual al anterior.");
		}
		if (!ejemplaresRepo.existsById(actual)) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("El ejemplar no existe.");
		}
		if (ejemplaresRepo.existsById(nuevo)) {
			return ResponseEntity.status(HttpStatus.CONFLICT).body("Ya existe un ejemplar con ese Nro. de inventario.");
		}
		try {
			ejemplaresRepo.cambiarCodinv(actual, nuevo);
		} catch (DataIntegrityViolationException ex) {
			return ResponseEntity.status(HttpStatus.CONFLICT)
					.body("No se puede modificar: el ejemplar tiene préstamos asociados.");
		}
		return ResponseEntity.ok("Ejemplar se modificó correctamente.");
	}

	@Transactional
	public ResponseEntity<String> darBaja(int codinv, String login) {
		Optional<EjemplaresModel> opt = ejemplaresRepo.findById(codinv);
		if (opt.isEmpty()) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("El ejemplar no existe.");
		}
		EjemplaresModel e = opt.get();
		if (e.getDisponible() == 0) {
			return ResponseEntity.status(HttpStatus.CONFLICT)
					.body("No se puede dar de baja: el ejemplar está prestado.");
		}
		Optional<UsuarioModel> usuario = usuarioRepo.findById(login);
		if (usuario.isEmpty()) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("El usuario no existe.");
		}
		e.setEstado(0);
		e.setPerAnula(usuario.get());
		ejemplaresRepo.save(e);
		return ResponseEntity.ok("Ejemplar dado de baja correctamente.");
	}

	@Transactional
	public ResponseEntity<String> darAlta(int codinv) {
		Optional<EjemplaresModel> opt = ejemplaresRepo.findById(codinv);
		if (opt.isEmpty()) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("El ejemplar no existe.");
		}
		EjemplaresModel e = opt.get();
		e.setEstado(1);
		e.setPerAnula(null);
		ejemplaresRepo.save(e);
		return ResponseEntity.ok("Ejemplar habilitado correctamente.");
	}

	@Transactional
	public ResponseEntity<String> cambiarDisponible(int codinv) {
		Optional<EjemplaresModel> opt = ejemplaresRepo.findById(codinv);
		if (opt.isEmpty()) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("El ejemplar no existe.");
		}
		EjemplaresModel e = opt.get();
		e.setDisponible(e.getDisponible() == 1 ? 0 : 1);
		ejemplaresRepo.save(e);
		return ResponseEntity.ok("Disponibilidad modificada correctamente.");
	}

	public ResponseEntity<Resource> verPdf(int codt) {
	    Optional<TextosModel> texto = textosRepo.findById(codt);
	    if (texto.isEmpty() || texto.get().getEstado() == null || texto.get().getEstado() != 1) {
	        return ResponseEntity.notFound().build();
	    }

	    Path ruta = Path.of(dirPdf, codt + ".pdf").normalize();
	    if (!Files.exists(ruta)) {
	        return ResponseEntity.notFound().build();
	    }

	    return ResponseEntity.ok()
	            .contentType(MediaType.APPLICATION_PDF)
	            .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"" + codt + ".pdf\"")
	            .body(new FileSystemResource(ruta));
	}
}
