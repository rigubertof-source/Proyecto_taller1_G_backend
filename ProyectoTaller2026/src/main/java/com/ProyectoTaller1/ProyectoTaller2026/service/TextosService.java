package com.ProyectoTaller1.ProyectoTaller2026.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ProyectoTaller1.ProyectoTaller2026.model.AutoresModel;
import com.ProyectoTaller1.ProyectoTaller2026.model.EscribenModel;
import com.ProyectoTaller1.ProyectoTaller2026.model.TextosModel;
import com.ProyectoTaller1.ProyectoTaller2026.model.TipotexModel;
import com.ProyectoTaller1.ProyectoTaller2026.model.TiposModel;
import com.ProyectoTaller1.ProyectoTaller2026.repository.AutoresRepo;
import com.ProyectoTaller1.ProyectoTaller2026.repository.TextosRepo;
import com.ProyectoTaller1.ProyectoTaller2026.repository.TiposRepo;

@Service
public class TextosService {

    @Autowired
    private TextosRepo textosRepo;

    @Autowired
    private TiposRepo tiposRepo;

    @Autowired
    private AutoresRepo autoresRepo;


    public Optional<TextosModel> getTexto(int codt) {
        return textosRepo.findById(codt);
    }

    public Optional<TextosModel> getTextoPorIsbn(String isbn) {
        if (isbn == null || isbn.trim().isEmpty()) {
            return Optional.empty();
        }
        return textosRepo.findByIsbn(isbn.trim());
    }

    public List<TextosModel> listarTextosPorTituloOAutor(String bus) {
        if (bus == null || bus.trim().isEmpty()) {
            return Collections.emptyList();
        }
        return textosRepo.listaDeTextosPorTituloOAutor(bus.trim());
    }

    public List<TextosModel> getTextosXArea(int coda) {
        return textosRepo.listaDeTextosXArea(coda);
    }

    public List<TextosModel> getTextosXEditorial(int code) {
        return textosRepo.listaDeTextosXEditorial(code);
    }

    public List<TextosModel> getTextosXFechas(LocalDate fechaIni, LocalDate fechaFin) {
        if (fechaIni == null || fechaFin == null || fechaIni.isAfter(fechaFin)) {
            return Collections.emptyList();
        }
        return textosRepo.listaDeTextosXFechas(fechaIni, fechaFin);
    }

    public List<TextosModel> listaDeTextos() {
        return textosRepo.findAll();
    }

    public List<TextosModel> getTextosXTipo(int codtipo) {
        return textosRepo.listaDeTextosXTipo(codtipo);
    }


    private void aplicarTipos(TextosModel destino, List<TiposModel> nuevos) {
        if (nuevos == null) return; // el front no envió tipos: no se tocan
        if (destino.getTiposTextos() == null) {
            destino.setTiposTextos(new ArrayList<>());
        }

        Set<Integer> ids = nuevos.stream()
                .map(TiposModel::getCodtipo)
                .collect(Collectors.toSet());

        destino.getTiposTextos().removeIf(tt -> !ids.contains(tt.getTipo().getCodtipo()));

        Set<Integer> existentes = destino.getTiposTextos().stream()
                .map(tt -> tt.getTipo().getCodtipo())
                .collect(Collectors.toSet());

        for (Integer id : ids) {
            if (!existentes.contains(id)) {
                TiposModel tipo = tiposRepo.findById(id)
                        .orElseThrow(() -> new IllegalArgumentException("El tipo no existe: " + id));
                TipotexModel tt = new TipotexModel();
                tt.setTipo(tipo);
                tt.setTexto(destino);
                destino.getTiposTextos().add(tt);
            }
        }
    }

    private void aplicarAutores(TextosModel destino, List<AutoresModel> nuevos) {
        if (nuevos == null) return; 
        if (destino.getAutoresEscritos() == null) {
            destino.setAutoresEscritos(new ArrayList<>());
        }

        Set<Integer> ids = nuevos.stream()
                .map(AutoresModel::getCoda)
                .collect(Collectors.toSet());

        destino.getAutoresEscritos().removeIf(e -> !ids.contains(e.getAutor().getCoda()));

        Set<Integer> existentes = destino.getAutoresEscritos().stream()
                .map(e -> e.getAutor().getCoda())
                .collect(Collectors.toSet());

        for (Integer id : ids) {
            if (!existentes.contains(id)) {
                AutoresModel autor = autoresRepo.findById(id)
                        .orElseThrow(() -> new IllegalArgumentException("El autor no existe: " + id));
                EscribenModel e = new EscribenModel();
                e.setAutor(autor);
                e.setTexto(destino);
                destino.getAutoresEscritos().add(e);
            }
        }
    }


    @Transactional
    public ResponseEntity<String> addTexto(TextosModel texto) {
    	
        if (texto.getTitulo() == null || texto.getTitulo().trim().isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("El título es obligatorio.");
        }

        if (texto.getIsbn() != null && !texto.getIsbn().trim().isEmpty()) {
            String isbn = texto.getIsbn().trim();
            if (textosRepo.existsByIsbn(isbn)) {
                return ResponseEntity.status(HttpStatus.CONFLICT)
                        .body("Ya existe un texto con ese ISBN.");
            }
            texto.setIsbn(isbn);
        }

        if (textosRepo.existsByTituloIgnoreCase(texto.getTitulo().trim())) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body("Ya existe un texto con ese título.");
        }

        texto.setTitulo(texto.getTitulo().trim());

        List<TiposModel> tipos = texto.getTiposList();
        List<AutoresModel> autores = texto.getAutoresList();
        texto.setTiposTextos(new ArrayList<>());
        texto.setAutoresEscritos(new ArrayList<>());
        try {
            aplicarTipos(texto, tipos);
            aplicarAutores(texto, autores);
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ex.getMessage());
        }

        textosRepo.save(texto);
        return ResponseEntity.ok("Texto se adicionó correctamente.");
    }


    @Transactional
    public ResponseEntity<String> updateTexto(TextosModel texto) {
        Optional<TextosModel> existing = textosRepo.findById(texto.getCodt());
        if (existing.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("El texto no existe.");
        }

        TextosModel toUpdate = existing.get();

        String nuevoTitulo = (texto.getTitulo() != null) ? texto.getTitulo().trim() : null;
        String nuevoIsbn   = (texto.getIsbn()   != null) ? texto.getIsbn().trim()   : null;

        boolean cambioTitulo = nuevoTitulo != null
                && !nuevoTitulo.equalsIgnoreCase(toUpdate.getTitulo());

        boolean cambioIsbn = (nuevoIsbn != null && !nuevoIsbn.isEmpty())
                && !nuevoIsbn.equalsIgnoreCase(toUpdate.getIsbn());

        if (cambioTitulo && textosRepo.existsByTituloIgnoreCase(nuevoTitulo)) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body("Ya existe un texto con ese título.");
        }

        if (cambioIsbn && textosRepo.existsByIsbn(nuevoIsbn)) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body("Ya existe un texto con ese ISBN.");
        }

        if (nuevoTitulo != null) toUpdate.setTitulo(nuevoTitulo);
        if (nuevoIsbn != null && !nuevoIsbn.isEmpty()) toUpdate.setIsbn(nuevoIsbn);
        if (texto.getResumen() != null)   toUpdate.setResumen(texto.getResumen());
        if (texto.getEdicion() != null)   toUpdate.setEdicion(texto.getEdicion());
        if (texto.getFechapub() != null)  toUpdate.setFechapub(texto.getFechapub());
        if (texto.getArea() != null)      toUpdate.setArea(texto.getArea());
        if (texto.getEditorial() != null) toUpdate.setEditorial(texto.getEditorial());

        try {
            aplicarTipos(toUpdate, texto.getTiposList());
            aplicarAutores(toUpdate, texto.getAutoresList());
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ex.getMessage());
        }

        textosRepo.save(toUpdate);
        return ResponseEntity.ok("Texto se modificó correctamente.");
    }


    @Transactional
    public ResponseEntity<String> darBaja(int codt) {
        return cambiarEstado(codt, 0, "Texto se dio de baja correctamente.");
    }

    @Transactional
    public ResponseEntity<String> habilitar(int codt) {
        return cambiarEstado(codt, 1, "Texto se habilitó correctamente.");
    }

    private ResponseEntity<String> cambiarEstado(int codt, int estado, String msg) {
        Optional<TextosModel> existing = textosRepo.findById(codt);
        if (existing.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("El texto no existe.");
        }
        TextosModel t = existing.get();
        t.setEstado(estado);
        textosRepo.save(t);
        return ResponseEntity.ok("El texto".equals("") ? "" : msg);
    }
}