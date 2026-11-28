package com.ProyectoTaller1.ProyectoTaller2026.controller;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.ProyectoTaller1.ProyectoTaller2026.model.TiposModel;
import com.ProyectoTaller1.ProyectoTaller2026.service.TiposService;

@RestController
public class TiposController {
	@Autowired
    public TiposService tiposer;
    
    @GetMapping("/tipos")
    public List<TiposModel> listaDeTipos(){
        return tiposer.listaDeTipos();
    }

    @GetMapping("/tiposNom/{bus}")
	public List<TiposModel> listaDeTiposNombre(@PathVariable String bus) {
		return tiposer.listarTiposPorNombre(bus);
	}

    @GetMapping("/tiposPorEstado/{xestado}")
	public List<TiposModel> getTiposEstado(@PathVariable int xestado) {
		return tiposer.getTiposEstado(xestado);
	}
    
    @GetMapping("/tipos/{codtipo}")
    public Optional<TiposModel> getTipo(@PathVariable("codtipo") int codtipo) {
        return tiposer.getTipo(codtipo);
    }

    @PostMapping("/tipos")
    public ResponseEntity<String> addTipo(@RequestBody TiposModel tipo) {
        return tiposer.addTipo(tipo);
    }

    @PutMapping("/tipos")
    public ResponseEntity<String> updateTipo(@RequestBody TiposModel tipo) {
        return tiposer.updateTipo(tipo);
    }
}
