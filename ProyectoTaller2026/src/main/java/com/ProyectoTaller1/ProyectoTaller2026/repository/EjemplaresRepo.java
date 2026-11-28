package com.ProyectoTaller1.ProyectoTaller2026.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.ProyectoTaller1.ProyectoTaller2026.model.EjemplaresModel;
import com.ProyectoTaller1.ProyectoTaller2026.model.dto.EjemplarDispDTO;

import jakarta.transaction.Transactional;

public interface EjemplaresRepo extends JpaRepository<EjemplaresModel, Integer> {
	List<EjemplaresModel> findByTexto_CodtOrderByCodinv(int codt);

    // @Id no se puede cambiar con save(), por eso va un UPDATE directo
    @Transactional
    @Modifying(clearAutomatically = true)
    @Query(value = "UPDATE ejemplares SET codinv = :nuevo WHERE codinv = :actual", nativeQuery = true)
    int cambiarCodinv(@Param("actual") int actual, @Param("nuevo") int nuevo);
    @Query("SELECT DISTINCT e.texto.codt FROM EjemplaresModel e WHERE e.estado = 1")
    List<Integer> codtConEjemplaresActivos();
    @Query("""
            SELECT new com.ProyectoTaller1.ProyectoTaller2026.model.dto.EjemplarDispDTO(e.codinv, e.texto.titulo)
            FROM EjemplaresModel e
            WHERE e.estado = 1 AND e.disponible = 1
            ORDER BY e.texto.titulo, e.codinv
            """)
        List<EjemplarDispDTO> disponibles();
}
