package com.ProyectoTaller1.ProyectoTaller2026.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.ProyectoTaller1.ProyectoTaller2026.model.AreasModel;


public interface AreasRepo extends JpaRepository<AreasModel, Integer> {
	@Query(
		    value = "SELECT * FROM areas"
		    		+ " i WHERE UPPER(i.nombre) LIKE UPPER('%' || :buscar || '%')",
		    nativeQuery = true
		)
		List<AreasModel> listaDeAreasQuery(@Param("buscar") String buscar);
	@Query(
		    value = "SELECT * FROM areas " +
		            "i WHERE i.estado = :xestado",
		    nativeQuery = true
		)
		List<AreasModel> listaDeAreasXestado(
		    @Param("xestado") int xestado
		);
	boolean existsByNombreIgnoreCase(String nombre);

	boolean existsByNombreIgnoreCaseAndCodaNot(String nombre, Integer coda);
}
