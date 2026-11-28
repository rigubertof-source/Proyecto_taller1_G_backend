package com.ProyectoTaller1.ProyectoTaller2026.repository;

import java.util.List;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.ProyectoTaller1.ProyectoTaller2026.model.DdevolModel;
import com.ProyectoTaller1.ProyectoTaller2026.model.DdevolModelPk;
import com.ProyectoTaller1.ProyectoTaller2026.model.dto.DetalleDevolDTO;

public interface DdevolRepo extends JpaRepository<DdevolModel, DdevolModelPk>{
	@Query("SELECT d FROM DdevolModel d WHERE d.id.codd = :codd")
    List<DdevolModel> porCodd(@Param("codd") int codd);

    @Query("""
        SELECT new com.ProyectoTaller1.ProyectoTaller2026.model.dto.DetalleDevolDTO(d.id.codinv, t.titulo)
        FROM DdevolModel d JOIN d.ejemplar e JOIN e.texto t
        WHERE d.id.codd = :codd
        ORDER BY t.titulo
        """)
    List<DetalleDevolDTO> detalle(@Param("codd") int codd);
}
