package com.ProyectoTaller1.ProyectoTaller2026.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.ProyectoTaller1.ProyectoTaller2026.model.AreasModel;
import com.ProyectoTaller1.ProyectoTaller2026.model.TiposModel;

public interface TiposRepo extends JpaRepository<TiposModel, Integer> {
	@Query(
		    value = "SELECT * FROM tipos"
		    		+ " i WHERE UPPER(i.nombre) LIKE UPPER('%' || :buscar || '%')",
		    nativeQuery = true
		)
		List<TiposModel> listaDeTiposQuery(@Param("buscar") String buscar);
	@Query(
		    value = "SELECT * FROM tipos " +
		            "i WHERE i.estado = :xestado",
		    nativeQuery = true
		)
		List<TiposModel> listaDeTiposXestado(
		    @Param("xestado") int xestado
		);
	boolean existsByNombreIgnoreCase(String nombre);
}
