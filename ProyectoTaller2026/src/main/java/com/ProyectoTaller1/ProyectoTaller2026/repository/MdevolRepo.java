package com.ProyectoTaller1.ProyectoTaller2026.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.ProyectoTaller1.ProyectoTaller2026.model.MdevolModel;
import com.ProyectoTaller1.ProyectoTaller2026.model.dto.AnularDevolDTO;

public interface MdevolRepo extends JpaRepository<MdevolModel, Integer>{
	@Query("SELECT COALESCE(MAX(m.codd), 0) + 1 FROM MdevolModel m")
    int siguienteCodd();
	@Query("""
	        SELECT new com.ProyectoTaller1.ProyectoTaller2026.model.dto.AnularDevolDTO(
	            m.codd, m.fecha, m.estado, pr.codp, d.ci, pe.nombre, pe.ap, pe.am)
	        FROM MdevolModel m JOIN m.mprestamo pr JOIN pr.datos d JOIN d.persona pe
	        ORDER BY m.codd DESC
	        """)
	    List<AnularDevolDTO> listarDevoluciones();
}
