package com.ProyectoTaller1.ProyectoTaller2026.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ProyectoTaller1.ProyectoTaller2026.exception.UsuariosAlreadyExistsException;
import com.ProyectoTaller1.ProyectoTaller2026.model.MenusModel;
import com.ProyectoTaller1.ProyectoTaller2026.model.RolesModel;
import com.ProyectoTaller1.ProyectoTaller2026.model.UsuarioModel;
import com.ProyectoTaller1.ProyectoTaller2026.model.dto.RolesDto;
import com.ProyectoTaller1.ProyectoTaller2026.repository.MenusRepo;
import com.ProyectoTaller1.ProyectoTaller2026.repository.RolesRepo;
import com.ProyectoTaller1.ProyectoTaller2026.repository.UsuarioRepo;

import io.jsonwebtoken.lang.Collections;

@Service
public class RolesService {
	@Autowired
	private RolesRepo rolRepo;
	@Autowired
	private UsuarioRepo usuarioRepo;

	public Optional<RolesModel> getRoles(int codr) {
		return rolRepo.findById(codr);

	}
	public List<RolesDto> listarRolesPorNombre(String bus) {
        if (bus == null || bus.trim().isEmpty()) {
            return Collections.emptyList();
        }
        return rolRepo.listaDeRolesQuery(bus.trim());
    }
	 public List<RolesModel> getRolesEstado(int xestado) {
	        return rolRepo.listaDeRolesXestado(xestado);
	    }

	 public ResponseEntity<String> addRoles(RolesModel rol) {
	        if (rolRepo.existsByNombreIgnoreCase(rol.getNombre().trim())) {
	            return ResponseEntity.status(HttpStatus.CONFLICT)
	                    .body("Ya existe un rol con ese nombre.");
	        }
	        rol.setNombre(rol.getNombre().trim());
	        rolRepo.save(rol);
	        return ResponseEntity.ok("Rol se adicionó correctamente.");
	    }

	 public ResponseEntity<String> updateRol(RolesModel rol) {
	        String nombre = rol.getNombre().trim();

	        Optional<RolesModel> existing = rolRepo.findById(rol.getCodr());
	        if (existing.isEmpty()) {
	            return ResponseEntity.status(HttpStatus.NOT_FOUND)
	                    .body("El rol no existe.");
	        }

	        RolesModel toUpdate = existing.get();
	        boolean cambioNombre = !toUpdate.getNombre().equalsIgnoreCase(nombre);
	        boolean cambioEstado = toUpdate.getEstado() != rol.getEstado();

	        if (cambioNombre && rolRepo.existsByNombreIgnoreCase(nombre)) {
	            return ResponseEntity.status(HttpStatus.CONFLICT)
	                    .body("Ya existe un rol con ese nombre.");
	        }

	        toUpdate.setNombre(nombre);
	        toUpdate.setEstado(rol.getEstado());
	        rolRepo.save(toUpdate);

	        if (cambioEstado && !cambioNombre) {
	            String accion = (rol.getEstado() == 1) ? "habilitó" : "inhabilitó";
	            return ResponseEntity.ok("Rol se " + accion + " correctamente.");
	        }
	        return ResponseEntity.ok("Rol se modificó correctamente.");
	    }

	public List<RolesModel> listaDeRoles() {
		return rolRepo.findAll();
	}

	@Transactional(readOnly = true)
	public List<RolesDto> rolesDeUsuario(String login) {
		UsuarioModel usuario = usuarioRepo.findByLogin(login)
				.orElseThrow(() -> new UsuariosAlreadyExistsException("Usuario no encontrado"));

		return usuario.getRoles().stream().filter(r -> r.getEstado() == 1)
				.map(r -> new RolesDto(r.getCodr(), r.getNombre())).toList();
	}
	@Autowired
	private MenusRepo menusRepo;   

	@Transactional
	public ResponseEntity<String> asignarMenusARol(Integer codr, List<Integer> codigosMenus) {
	    Optional<RolesModel> rolOpt = rolRepo.findById(codr);
	    if (rolOpt.isEmpty()) {
	        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("El rol no existe.");
	    }

	    RolesModel rol = rolOpt.get();
	    List<MenusModel> menusAsignados = menusRepo.findAllById(codigosMenus);

	    rol.setMenus(menusAsignados);

	    rolRepo.save(rol);
	    return ResponseEntity.ok("Menús asignados correctamente al rol.");
	}
	
}
