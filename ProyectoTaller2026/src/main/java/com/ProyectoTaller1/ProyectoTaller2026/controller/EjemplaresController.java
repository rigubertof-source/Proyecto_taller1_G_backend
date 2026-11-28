package com.ProyectoTaller1.ProyectoTaller2026.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.core.io.Resource;
import com.ProyectoTaller1.ProyectoTaller2026.model.EjemplaresModel;
import com.ProyectoTaller1.ProyectoTaller2026.model.TextosModel;
import com.ProyectoTaller1.ProyectoTaller2026.service.EjemplaresService;
import com.ProyectoTaller1.ProyectoTaller2026.service.TextosService;

@RestController
@RequestMapping("/ejemplares")
public class EjemplaresController {

    @Autowired private EjemplaresService ejemplaresService;

    @GetMapping("/texto/{codt}")
    public List<EjemplaresModel> listarPorTexto(@PathVariable int codt) {
        return ejemplaresService.listarPorTexto(codt);
    }
    @GetMapping("/textos-activos")
    public List<Integer> textosActivos() {
        return ejemplaresService.textosConEjemplaresActivos();
    }
    @PostMapping("/texto/{codt}")
    public ResponseEntity<String> agregar(@PathVariable int codt,
                                          @RequestParam int codinv,
                                          @RequestParam String login) {
        return ejemplaresService.addEjemplar(codt, codinv, login);
    }

    @PutMapping("/{codinv}/codinv")
    public ResponseEntity<String> modificar(@PathVariable int codinv, @RequestParam int nuevo) {
        return ejemplaresService.cambiarCodinv(codinv, nuevo);
    }

    @PutMapping("/{codinv}/baja")
    public ResponseEntity<String> baja(@PathVariable int codinv, @RequestParam String login) {
        return ejemplaresService.darBaja(codinv, login);
    }

    @PutMapping("/{codinv}/alta")
    public ResponseEntity<String> alta(@PathVariable int codinv) {
        return ejemplaresService.darAlta(codinv);
    }

    @PutMapping("/{codinv}/disponible")
    public ResponseEntity<String> disponible(@PathVariable int codinv) {
        return ejemplaresService.cambiarDisponible(codinv);
    }
    @GetMapping("/pdf/{codt}")
    public ResponseEntity<Resource> verPdf(@PathVariable int codt) {
        return ejemplaresService.verPdf(codt);
    }
}
