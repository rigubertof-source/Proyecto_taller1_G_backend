package com.ProyectoTaller1.ProyectoTaller2026.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.ProyectoTaller1.ProyectoTaller2026.model.ProcesosModel;
import com.ProyectoTaller1.ProyectoTaller2026.service.ProcesosService;


@RestController
public class ProcesoController {
	@Autowired
	public ProcesosService procser;
	
	@GetMapping("/procesos")
	public List<ProcesosModel> listaDeProcesos(){
		return procser.listaDeProceso();
	}

    @GetMapping("/procesos/{codp}")
    public Optional<ProcesosModel> getProcesos(@PathVariable("codp") int codp) {
        return procser.getProceso(codp);
    }
    @GetMapping("/procesos/nom/{bus}")
    public List<ProcesosModel> listaDeProcesosNombre(@PathVariable String bus) {
        return procser.listarProcesosPorNombre(bus);
    }
    @GetMapping("/procesos/estado/{xestado}")
    public List<ProcesosModel> getProcesosEstado(@PathVariable int xestado) {
        return procser.getProcesosEstado(xestado);
    }
    
    @PostMapping("/procesos")
    public ResponseEntity<String> addProceso(@RequestBody ProcesosModel proceso) {
        return procser.addProceso(proceso);
    }

    @PutMapping("/procesos")
    public ResponseEntity<String> updateProceso(@RequestBody ProcesosModel proceso) {
        return procser.updateProceso(proceso);
    }
   
}
