package com.ProyectoTaller1.ProyectoTaller2026.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.ProyectoTaller1.ProyectoTaller2026.model.EditorialesModel;

public interface EditorialesRepo extends JpaRepository<EditorialesModel, Integer> {
	@Query(value = "SELECT * FROM editoriales i WHERE UPPER(i.nombre) LIKE UPPER('%' || :buscar || '%')",
	           nativeQuery = true)
	    List<EditorialesModel> listaDeEditorialesQuery(@Param("buscar") String buscar);

	    @Query(value = "SELECT * FROM editoriales i WHERE i.estado = :xestado",
	           nativeQuery = true)
	    List<EditorialesModel> listaDeEditorialesXestado(@Param("xestado") int xestado);

	    boolean existsByNombreIgnoreCase(String nombre);
}
