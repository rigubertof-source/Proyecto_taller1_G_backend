
package com.ProyectoTaller1.ProyectoTaller2026.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.ProyectoTaller1.ProyectoTaller2026.model.dto.*;
import com.ProyectoTaller1.ProyectoTaller2026.service.PrestamoService;

@RestController
@RequestMapping("/prestamos")
public class PrestamoController {

    @Autowired private PrestamoService service;

    @GetMapping
    public List<PrestamoDTO> listar() { return service.listar(); }

    @GetMapping("/{codp}/detalle")
    public List<DetallePrestamoDTO> detalle(@PathVariable int codp) { return service.detalle(codp); }

    @GetMapping("/estudiantes")
    public List<EstudianteDTO> estudiantes() { return service.estudiantes(); }

    @GetMapping("/ejemplares-disponibles")
    public List<EjemplarDispDTO> disponibles() { return service.ejemplaresDisponibles(); }
    
    @GetMapping("/persona/{codper}")
    public List<PrestamoDTO> listarPorCodper(@PathVariable Integer codper) {
        return service.listarPorCodper(codper); // Recuerda crear este método en el Service
    }
    @PostMapping
    public ResponseEntity<String> agregar(@RequestBody PrestamoRequest req) {
        return service.addPrestamo(req);
    }

    @DeleteMapping("/{codp}")
    public ResponseEntity<String> eliminar(@PathVariable int codp) {
        return service.eliminar(codp);
    }
}