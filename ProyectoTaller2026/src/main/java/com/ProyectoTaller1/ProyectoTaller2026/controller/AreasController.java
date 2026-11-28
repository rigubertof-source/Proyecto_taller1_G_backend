package com.ProyectoTaller1.ProyectoTaller2026.controller;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.ProyectoTaller1.ProyectoTaller2026.model.AreasModel;
import com.ProyectoTaller1.ProyectoTaller2026.service.AreasService;

@RestController
public class AreasController {
	@Autowired
    public AreasService areaser;
    
    @GetMapping("/areas")
    public List<AreasModel> listaDeAreas(){
        return areaser.listaDeAreas();
    }

    @GetMapping("/areasNom/{bus}")
	public List<AreasModel> listaDeEstudiantesNombre(@PathVariable String bus) {
		return areaser.listarAreaspornombre(bus);
	}

    @GetMapping("/areasPorEstado/{xestado}")
	public List<AreasModel> getPersonasTipo(@PathVariable int xestado) {
		return areaser.getAreasEstado(xestado);
	}
    
    @GetMapping("/areas/{coda}")
    public Optional<AreasModel> getArea(@PathVariable("coda") int coda) {
        return areaser.getArea(coda);
    }

    
    
    @PostMapping("/areas")
    public ResponseEntity<String> addArea(@RequestBody AreasModel area) {
        return areaser.addArea(area);
    }

    @PutMapping("/areas")
    public ResponseEntity<String> updateArea(@RequestBody AreasModel area) {
        return areaser.updateArea(area);
    }
}
