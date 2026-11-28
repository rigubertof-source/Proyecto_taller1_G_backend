package com.ProyectoTaller1.ProyectoTaller2026.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.ProyectoTaller1.ProyectoTaller2026.model.MenusModel;
import com.ProyectoTaller1.ProyectoTaller2026.model.ProcesosModel;
import com.ProyectoTaller1.ProyectoTaller2026.model.RolesModel;
import com.ProyectoTaller1.ProyectoTaller2026.model.UsuarioModel;
import com.ProyectoTaller1.ProyectoTaller2026.repository.MenusRepo;
import com.ProyectoTaller1.ProyectoTaller2026.repository.ProcesosRepo;
import com.ProyectoTaller1.ProyectoTaller2026.repository.UsuarioRepo;

import io.jsonwebtoken.lang.Collections;

@Service
public class MenusService {
	@Autowired
	private MenusRepo menusRepo;
	@Autowired
	private UsuarioRepo usuRepo;

	public Optional<MenusModel> getMenu(int codm) {
		return menusRepo.findById(codm);

	}

	public List<MenusModel> listarMenusPorNombre(String bus) {
		if (bus == null || bus.trim().isEmpty()) {
			return Collections.emptyList();
		}
		return menusRepo.listaDeMenusQuery(bus.trim());
	}

	public List<MenusModel> getMenusEstado(int xestado) {
		return menusRepo.listaDeMenusXestado(xestado);
	}

	public ResponseEntity<String> addMenu(MenusModel menu) {
		if (menusRepo.existsByNombreIgnoreCase(menu.getNombre().trim())) {
			return ResponseEntity.status(HttpStatus.CONFLICT).body("Ya existe un menú con ese nombre.");
		}
		menu.setNombre(menu.getNombre().trim());
		menusRepo.save(menu);
		return ResponseEntity.ok("Menú se adicionó correctamente.");
	}

	public ResponseEntity<String> updateMenu(MenusModel menu) {
		String nombre = menu.getNombre().trim();

		Optional<MenusModel> existing = menusRepo.findById(menu.getCodm());
		if (existing.isEmpty()) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("El menú no existe.");
		}

		MenusModel toUpdate = existing.get();
		boolean cambioNombre = !toUpdate.getNombre().equalsIgnoreCase(nombre);
		boolean cambioEstado = toUpdate.getEstado() != menu.getEstado();

		if (cambioNombre && menusRepo.existsByNombreIgnoreCase(nombre)) {
			return ResponseEntity.status(HttpStatus.CONFLICT).body("Ya existe un menú con ese nombre.");
		}

		toUpdate.setNombre(nombre);
		toUpdate.setEstado(menu.getEstado());
		menusRepo.save(toUpdate);

		if (cambioEstado && !cambioNombre) {
			String accion = (menu.getEstado() == 1) ? "habilitó" : "inhabilitó";
			return ResponseEntity.ok("Menú se " + accion + " correctamente.");
		}
		return ResponseEntity.ok("Menú se modificó correctamente.");
	}

	public List<MenusModel> listaDeMenu() {
		return menusRepo.findAll();
	}

	@Transactional(readOnly = true)
	public List<MenusModel> menusPorRol(Integer codr, String login) {
		UsuarioModel usuario = usuRepo.findByLogin(login).orElseThrow();
		RolesModel rol = usuario.getRoles().stream().filter(r -> r.getCodr() == codr && r.getEstado() == 1).findFirst()
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.FORBIDDEN));
		return rol.getMenus();
	}
	
	@Autowired 
	private ProcesosRepo procesosRepo;
	@Transactional // Importante para que guarde los cambios en la tabla intermedia
    public ResponseEntity<String> asignarProcesosAMenu(Integer codm, List<Integer> codigosProcesos) {
        Optional<MenusModel> menuOpt = menusRepo.findById(codm);
        
        if (menuOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("El menú no existe.");
        }

        MenusModel menu = menuOpt.get();

        // Buscamos todos los procesos que coincidan con los IDs enviados desde Angular
        List<ProcesosModel> procesosAsignados = procesosRepo.findAllById(codigosProcesos);
        
        // Si la lista llega vacía desde Angular, se guardará vacía (quitando todas las asignaciones)
        menu.setProcesos(procesosAsignados);

        // Guardamos el menú. JPA actualizará la tabla "mepro" automáticamente.
        menusRepo.save(menu);

        return ResponseEntity.ok("Procesos asignados correctamente al menú.");
    }
}
