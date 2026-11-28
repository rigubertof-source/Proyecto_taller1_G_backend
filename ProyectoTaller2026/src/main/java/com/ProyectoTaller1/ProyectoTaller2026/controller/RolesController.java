package com.ProyectoTaller1.ProyectoTaller2026.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.ProyectoTaller1.ProyectoTaller2026.model.RolesModel;
import com.ProyectoTaller1.ProyectoTaller2026.model.dto.RolesDto;
import com.ProyectoTaller1.ProyectoTaller2026.service.RolesService;



@RestController
public class RolesController {
	@Autowired
	public RolesService rolser;
	
	@GetMapping("/roles")
	public List<RolesModel> listaDeuRoles(){
		return rolser.listaDeRoles();
	}
	 @GetMapping("/rolesNom/{bus}")
	    public List<RolesDto> listaDeRolesNombre(@PathVariable String bus) {
	        return rolser.listarRolesPorNombre(bus);
	    }
	 @GetMapping("/rolesPorEstado/{xestado}")
	    public List<RolesModel> getRolesEstado(@PathVariable int xestado) {
	        return rolser.getRolesEstado(xestado);
	    }
    @GetMapping("/roles/{codr}")
    public Optional<RolesModel> getRoles(@PathVariable("codr") int codr) {
        return rolser.getRoles(codr);
    }
    @Autowired
    private RolesService rolesService;

    @GetMapping("/rolespersona")
    public List<RolesDto> misRoles(Authentication auth) {
        return rolesService.rolesDeUsuario(auth.getName());
    }
   
    @PostMapping("/roles")
    public ResponseEntity<String> addRoles(@RequestBody RolesModel rol) {
        return rolser.addRoles(rol);
    }

    @PutMapping("/roles")
    public ResponseEntity<String> updateRoles(@RequestBody RolesModel rol) {
        return rolser.updateRol(rol);
    }
 // RolesController.java
    @PutMapping("/roles/{codr}/menus")
    public ResponseEntity<String> asignarMenusARol(
            @PathVariable Integer codr,
            @RequestBody List<Integer> codigosMenus) {
        return rolesService.asignarMenusARol(codr, codigosMenus);
    }
   
}
