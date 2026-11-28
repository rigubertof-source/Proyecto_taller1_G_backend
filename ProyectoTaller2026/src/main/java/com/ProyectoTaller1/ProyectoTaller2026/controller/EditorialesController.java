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

import com.ProyectoTaller1.ProyectoTaller2026.model.EditorialesModel;
import com.ProyectoTaller1.ProyectoTaller2026.service.EditorialesService;

@RestController
public class EditorialesController {
	 @Autowired
	    private EditorialesService editorialesService;

	    @GetMapping("/editoriales")
	    public List<EditorialesModel> listar() {
	        return editorialesService.listaDeEditoriales();
	    }

	    @GetMapping("/editorialesNom/{bus}")
	    public List<EditorialesModel> porNombre(@PathVariable String bus) {
	        return editorialesService.listarEditorialesPorNombre(bus);
	    }

	    @GetMapping("/editorialesPorEstado/{xestado}")
	    public List<EditorialesModel> porEstado(@PathVariable int xestado) {
	        return editorialesService.getEditorialesEstado(xestado);
	    }

	    @GetMapping("/editoriales/{code}")
	    public ResponseEntity<EditorialesModel> porId(@PathVariable int code) {
	        return editorialesService.getEditorial(code)
	                .map(ResponseEntity::ok)
	                .orElse(ResponseEntity.notFound().build());
	    }

	    @PostMapping("/editoriales")
	    public ResponseEntity<String> crear(@RequestBody EditorialesModel editorial) {
	        return editorialesService.addEditorial(editorial);
	    }

	    @PutMapping("/editoriales")
	    public ResponseEntity<String> modificar(@RequestBody EditorialesModel editorial) {
	        return editorialesService.updateEditorial(editorial);
	    }
}
