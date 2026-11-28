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

import com.ProyectoTaller1.ProyectoTaller2026.model.MenusModel;
import com.ProyectoTaller1.ProyectoTaller2026.service.MenusService;

@RestController
public class MenusController {
	@Autowired
	public MenusService menuser;
	
	@GetMapping("/menus")
	public List<MenusModel> listaDeMenus(){
		return menuser.listaDeMenu();
	}

    @GetMapping("/menus/{codm}")
    public Optional<MenusModel> getMenus(@PathVariable("codm") int codm) {
        return menuser.getMenu(codm);
    }
    @GetMapping("/menus/rol/{codr}")
    public List<MenusModel> menusPorRol(@PathVariable Integer codr, Authentication auth) {
        return menuser.menusPorRol(codr, auth.getName());
    }
    @GetMapping("/menusNom/{bus}")
    public List<MenusModel> listaDeMenusNombre(@PathVariable String bus) {
        return menuser.listarMenusPorNombre(bus);
    }
    @GetMapping("/menusPorEstado/{xestado}")
    public List<MenusModel> getMenusEstado(@PathVariable int xestado) {
        return menuser.getMenusEstado(xestado);
    }
    
    @PostMapping("/menus")
    public ResponseEntity<String> addMenu(@RequestBody MenusModel menu) {
        return menuser.addMenu(menu);
    }
    @PutMapping("/menus")
    public ResponseEntity<String> updateMenu(@RequestBody MenusModel menu) {
        return menuser.updateMenu(menu);
    }
    @PutMapping("/menus/{codm}/procesos")
    public ResponseEntity<String> asignarProcesos(@PathVariable int codm, @RequestBody List<Integer> codigosProcesos) {
        return menuser.asignarProcesosAMenu(codm, codigosProcesos);
    }
    
}
