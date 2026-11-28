package com.ProyectoTaller1.ProyectoTaller2026.service;

import java.io.InputStream;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import com.ProyectoTaller1.ProyectoTaller2026.exception.DatosDuplicadosException;
import com.ProyectoTaller1.ProyectoTaller2026.model.DatosModel;
import com.ProyectoTaller1.ProyectoTaller2026.model.PersonasModel;
import com.ProyectoTaller1.ProyectoTaller2026.model.TelefonoModel;
import com.ProyectoTaller1.ProyectoTaller2026.model.TelefonoModelPK;
import com.ProyectoTaller1.ProyectoTaller2026.model.dto.RespuestaPersonaDto;
import com.ProyectoTaller1.ProyectoTaller2026.repository.PersonasRepo;

@Service
public class PersonasService {
	@Autowired
	private PersonasRepo perRep;

	public PersonasModel getPersona(int codper) {
		return perRep.findById(codper)
				.orElseThrow(() -> new NoSuchElementException("no existe la persona con este id:" + codper));
	}

	public List<PersonasModel> listarPersonaspornombre(String bus) {
		if (bus == null || bus.trim().isEmpty()) {
			return Collections.emptyList();
		}
		return perRep.listaDePesonasQuery(bus.trim());
	}

	public List<Integer> codperConUsuario() {
	    return perRep.codperConUsuario();
	}
	
	public List<PersonasModel> getPersonasEstado(int xestado) {
		return perRep.listaDePersonasXestado(xestado);
	}

	public List<PersonasModel> getPersonasTipo(String tipo) {
		return perRep.listaDePersonasXtipo(tipo);
	}

	@Transactional
	public RespuestaPersonaDto addPersona(PersonasModel persona) {
	    validarDuplicados(persona, null);
	    persona.setCodper(null);
	    if (persona.getDatos() != null) {
	        persona.getDatos().setPersona(persona);
	    }
	    List<TelefonoModel> tels = new ArrayList<>();
	    if (persona.getTelefonos() != null) {
	        persona.getTelefonos().stream().map(t -> t.getId().getNumero()).distinct()
	                .forEach(n -> tels.add(new TelefonoModel(new TelefonoModelPK(null, n), persona)));
	    }
	    persona.setTelefonos(tels);
	    PersonasModel personaGuardada = perRep.save(persona);
	    
	    return new RespuestaPersonaDto("Se creó la persona correctamente", personaGuardada);
	}

	@Transactional
	public RespuestaPersonaDto updatePersona(PersonasModel persona) {
	    PersonasModel p = perRep.findById(persona.getCodper())
	            .orElseThrow(() -> new RuntimeException("No se encontró la persona con ID: " + persona.getCodper()));

	    validarDuplicados(persona, persona.getCodper());
	    p.setNombre(persona.getNombre());
	    p.setAp(persona.getAp());
	    p.setAm(persona.getAm());
	    p.setGenero(persona.getGenero());
	    p.setEstado(persona.getEstado());
	    p.setTipoper(persona.getTipoper());
	    p.setFoto(persona.getFoto());

	    sincronizarDatos(p, persona.getDatos());
	    sincronizarTelefonos(p, persona.getTelefonos());

	    PersonasModel personaActualizada = perRep.save(p);
	    
	    return new RespuestaPersonaDto("Se modificó la persona correctamente 123", personaActualizada);
	}

	private void sincronizarDatos(PersonasModel p, DatosModel nuevo) {
		if (nuevo == null) {
			p.setDatos(null);
			return;
		}
		DatosModel actual = p.getDatos();
		if (actual != null && actual.getCi() == nuevo.getCi()) {
			return;
		}
		if (actual != null) {
			p.setDatos(null);
			perRep.flush();
		}
		nuevo.setPersona(p);
		p.setDatos(nuevo);
	}

	private void sincronizarTelefonos(PersonasModel p, List<TelefonoModel> nuevos) {
		if (nuevos == null)
			return;

		Set<String> numeros = nuevos.stream().map(t -> t.getId().getNumero()).collect(Collectors.toSet());

		p.getTelefonos().removeIf(t -> !numeros.contains(t.getId().getNumero()));

		Set<String> actuales = p.getTelefonos().stream().map(t -> t.getId().getNumero()).collect(Collectors.toSet());

		numeros.stream().filter(n -> !actuales.contains(n))
				.forEach(n -> p.getTelefonos().add(new TelefonoModel(new TelefonoModelPK(p.getCodper(), n), p)));
	}

	public List<PersonasModel> listaDePersonas() {
		return perRep.findAll(Sort.by(
				Sort.Order.asc("ap").ignoreCase(),
				Sort.Order.asc("am").ignoreCase(),
				Sort.Order.asc("nombre").ignoreCase()));
	}

	@Value("${app.upload-dir:uploads}")
	private String uploadDir;

	@Transactional
	public PersonasModel subirFoto(int codper, MultipartFile file) throws IOException {
		PersonasModel p = getPersona(codper);
		String tipo = file.getContentType();
		if (file.isEmpty() || tipo == null) {
			throw new IllegalArgumentException("Archivo vacío o inválido");
		}
		String ext = switch (tipo) {
		case "image/jpeg" -> ".jpg";
		case "image/png" -> ".png";
		case "image/webp" -> ".webp";
		case "image/gif" -> ".gif";
		default -> throw new IllegalArgumentException("Solo se permiten imágenes JPG, PNG, WEBP o GIF");
		};
		Path dir = Paths.get(uploadDir).toAbsolutePath().normalize();
		Files.createDirectories(dir);
		 String uuidCorto = UUID.randomUUID().toString().replace("-", "").substring(0, 8);
		    String nombre = "persona_" + codper + "_" + uuidCorto + ext;
		try (InputStream in = file.getInputStream()) {
			Files.copy(in, dir.resolve(nombre), StandardCopyOption.REPLACE_EXISTING);
		}
		String anterior = p.getFoto();
		if (anterior != null && anterior.startsWith("persona_") && !anterior.contains("/")) {
		    Files.deleteIfExists(dir.resolve(anterior));
		}
		p.setFoto(nombre);
		return perRep.save(p);
	}

	private void validarDuplicados(PersonasModel persona, Integer codperActual) {
		boolean esNueva = (codperActual == null);
		int codper = esNueva ? -1 : codperActual;

		if (persona.getDatos() != null) {
			int ci = persona.getDatos().getCi();
			boolean existe = esNueva ? perRep.existsByDatos_Ci(ci) : perRep.existsByDatos_CiAndCodperNot(ci, codper);
			if (existe) {
				throw new DatosDuplicadosException("Ya existe una persona con la cédula " + ci);
			}
		}

		if (persona.getNombre() != null && persona.getAp() != null && persona.getAm() != null) {
			boolean existe = esNueva
					? perRep.existsByNombreIgnoreCaseAndApIgnoreCaseAndAmIgnoreCase(persona.getNombre().trim(),
							persona.getAp().trim(), persona.getAm().trim())
					: perRep.existsByNombreIgnoreCaseAndApIgnoreCaseAndAmIgnoreCaseAndCodperNot(
							persona.getNombre().trim(), persona.getAp().trim(), persona.getAm().trim(), codper);
			if (existe) {
				throw new DatosDuplicadosException("Ya existe una persona con el mismo nombre y apellidos");
			}
		}

		if (persona.getTelefonos() != null) {
			for (TelefonoModel t : persona.getTelefonos()) {
				String numero = t.getId().getNumero();
				if (perRep.telefonoUsadoPorOtra(numero, codper)) {
					throw new DatosDuplicadosException(
							"El número de teléfono " + numero + " ya está registrado en otra persona");
				}
			}
		}
	}
}
