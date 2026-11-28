package com.ProyectoTaller1.ProyectoTaller2026.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.ProyectoTaller1.ProyectoTaller2026.model.dto.*;
import com.ProyectoTaller1.ProyectoTaller2026.service.DevolucionesService;

@RestController
@RequestMapping("/devoluciones")
public class DevolucionesController {

    @Autowired private DevolucionesService service;

    @GetMapping("/prestamos")
    public List<DevolPrestamoDTO> prestamos() { return service.listarPrestamos(); }

    @PostMapping
    public ResponseEntity<String> guardar(@RequestBody DevolucionRequest req) {
        return service.guardarDevolucion(req);
    }
    @GetMapping
    public List<AnularDevolDTO> devoluciones() { return service.listarDevoluciones(); }

    @GetMapping("/{codd}/detalle")
    public List<DetalleDevolDTO> detalleDevolucion(@PathVariable int codd) {
        return service.detalleDevolucion(codd);
    }

    @DeleteMapping("/{codd}")
    public ResponseEntity<String> anular(@PathVariable int codd) { return service.anular(codd); }
}