package com.ProyectoTaller1.ProyectoTaller2026.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;

import com.ProyectoTaller1.ProyectoTaller2026.model.MprestamoModel;
import com.ProyectoTaller1.ProyectoTaller2026.model.dto.EstudianteDTO;
import com.ProyectoTaller1.ProyectoTaller2026.model.dto.PrestamoDTO;

import java.util.List;
import org.springframework.data.jpa.repository.Query;

public interface MprestamoRepo extends JpaRepository<MprestamoModel, Integer> {
	 @Query("SELECT COALESCE(MAX(m.codp), 0) + 1 FROM MprestamoModel m")
	    int siguienteCodp();

	    @Query("""
	        SELECT new com.ProyectoTaller1.ProyectoTaller2026.model.dto.PrestamoDTO(
	            m.codp, m.fecha, m.fini, m.ffin, m.tipopres, m.estado,
	            d.ci, p.nombre, p.ap, p.am)
	        FROM MprestamoModel m JOIN m.datos d JOIN d.persona p
	        ORDER BY m.codp DESC
	        """)
	    List<PrestamoDTO> listarTodos();
	    @Query("""
	    	    SELECT new com.ProyectoTaller1.ProyectoTaller2026.model.dto.PrestamoDTO(
	    	        m.codp, m.fecha, m.fini, m.ffin, m.tipopres, m.estado,
	    	        d.ci, p.nombre, p.ap, p.am)
	    	    FROM MprestamoModel m 
	    	    JOIN m.datos d 
	    	    JOIN d.persona p
	    	    WHERE p.codper = :codper
	    	    ORDER BY m.codp DESC
	    	    """)
	    	List<PrestamoDTO> listarPorCodper(@Param("codper") Integer codper);
	    @Query("""
	        SELECT new com.ProyectoTaller1.ProyectoTaller2026.model.dto.EstudianteDTO(
	            d.ci, p.nombre, p.ap, p.am)
	        FROM DatosModel d JOIN d.persona p
	        WHERE p.estado = 1 AND p.tipoper='P'
	        ORDER BY p.ap, p.am, p.nombre
	        """)
	    List<EstudianteDTO> listarEstudiantes();
}
