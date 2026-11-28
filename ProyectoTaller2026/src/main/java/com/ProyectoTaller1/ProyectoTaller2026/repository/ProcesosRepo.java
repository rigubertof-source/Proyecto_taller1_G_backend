package com.ProyectoTaller1.ProyectoTaller2026.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.ProyectoTaller1.ProyectoTaller2026.model.ProcesosModel;

public interface ProcesosRepo extends JpaRepository<ProcesosModel, Integer>{
	@Query(value = "SELECT * FROM procesos p WHERE UPPER(p.nombre) LIKE UPPER('%' || :buscar || '%')",
	           nativeQuery = true)
	    List<ProcesosModel> listaDeProcesosQuery(@Param("buscar") String buscar);

	    @Query(value = "SELECT * FROM procesos p WHERE p.estado = :xestado",
	           nativeQuery = true)
	    List<ProcesosModel> listaDeProcesosXestado(@Param("xestado") int xestado);

	    boolean existsByNombreIgnoreCase(String nombre);
}
