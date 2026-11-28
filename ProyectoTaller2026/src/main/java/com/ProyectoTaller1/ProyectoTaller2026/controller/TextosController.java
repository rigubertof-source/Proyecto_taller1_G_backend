package com.ProyectoTaller1.ProyectoTaller2026.controller;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ProyectoTaller1.ProyectoTaller2026.model.TextosModel;
import com.ProyectoTaller1.ProyectoTaller2026.service.TextosService;

@RestController
public class TextosController {
	@Autowired
	public TextosService textoser;

	// ---------- CONSULTAS ----------

	@GetMapping("/textos")
	public List<TextosModel> listaDeTextos() {
		return textoser.listaDeTextos();
	}

	@GetMapping("/textosFiltro/{bus}")
	public List<TextosModel> listaDeTextosFiltro(@PathVariable String bus) {
		return textoser.listarTextosPorTituloOAutor(bus);
	}

	@GetMapping("/textosIsbn/{isbn}")
	public Optional<TextosModel> getTextoPorIsbn(@PathVariable String isbn) {
		return textoser.getTextoPorIsbn(isbn);
	}

	@GetMapping("/textosPorArea/{coda}")
	public List<TextosModel> getTextosXArea(@PathVariable int coda) {
		return textoser.getTextosXArea(coda);
	}

	@GetMapping("/textosPorTipo/{codtipo}")
	public List<TextosModel> getTextosPorTipo(@PathVariable int codtipo) {
		return textoser.getTextosXTipo(codtipo);
	}

	@GetMapping("/textosPorEditorial/{code}")
	public List<TextosModel> getTextosXEditorial(@PathVariable int code) {
		return textoser.getTextosXEditorial(code);
	}

	@GetMapping("/textosPorFechas")
	public List<TextosModel> getTextosXFechas(
			@RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaIni,
			@RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaFin) {
		return textoser.getTextosXFechas(fechaIni, fechaFin);
	}

	@GetMapping("/textos/{codt}")
	public Optional<TextosModel> getTexto(@PathVariable("codt") int codt) {
		return textoser.getTexto(codt);
	}

	// ---------- ALTAS / MODIFICACIONES / BAJAS ----------

	@PostMapping("/textos")
	public ResponseEntity<String> addTexto(@RequestBody TextosModel texto) {
		return textoser.addTexto(texto);
	}

	@PutMapping("/textos")
	public ResponseEntity<String> updateTexto(@RequestBody TextosModel texto) {
		return textoser.updateTexto(texto);
	}

	@PutMapping("/textos/{codt}/baja")
	public ResponseEntity<String> baja(@PathVariable int codt) {
	    return textoser.darBaja(codt);
	}

	@PutMapping("/textos/{codt}/habilitar")
	public ResponseEntity<String> habilitar(@PathVariable int codt) {
	    return textoser.habilitar(codt);
	}
}
