package com.ProyectoTaller1.ProyectoTaller2026.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import com.ProyectoTaller1.ProyectoTaller2026.model.DprestamoModel;
import com.ProyectoTaller1.ProyectoTaller2026.model.DprestamoModelPk;
import com.ProyectoTaller1.ProyectoTaller2026.model.dto.DetallePrestamoDTO;

public interface DprestamoRepo extends JpaRepository<DprestamoModel, DprestamoModelPk> {

	@Query("""
	        SELECT new com.ProyectoTaller1.ProyectoTaller2026.model.dto.DetallePrestamoDTO(
	            e.codinv, 
	            t.titulo, 
	            e.estado,
	            (SELECT CONCAT(a.nombre, ' ', a.ap, ' ', a.am) 
	             FROM EscribenModel ae 
	             JOIN ae.autor a 
	             WHERE ae.texto = t AND a.coda = (SELECT MIN(a2.coda) FROM EscribenModel ae2 JOIN ae2.autor a2 WHERE ae2.texto = t))
	        )
	        FROM DprestamoModel d
	        JOIN d.ejemplar e
	        JOIN e.texto t
	        WHERE d.mprestamo.codp = :codp
	        """)
	    List<DetallePrestamoDTO> detalle(@Param("codp") int codp);
    @Query("SELECT d.id.codp, d.id.codinv, d.estado FROM DprestamoModel d")
    List<Object[]> pares();
}