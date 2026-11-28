package com.ProyectoTaller1.ProyectoTaller2026.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.ProyectoTaller1.ProyectoTaller2026.model.RolesModel;
import com.ProyectoTaller1.ProyectoTaller2026.model.dto.RolesDto;

public interface RolesRepo extends JpaRepository<RolesModel, Integer>{
	 @Query(value = "SELECT * FROM roles i WHERE UPPER(i.nombre) LIKE UPPER('%' || :buscar || '%')",
	           nativeQuery = true)
	    List<RolesDto> listaDeRolesQuery(@Param("buscar") String buscar);

	    @Query(value = "SELECT * FROM roles i WHERE i.estado = :xestado",
	           nativeQuery = true)
	    List<RolesModel> listaDeRolesXestado(@Param("xestado") int xestado);

	    boolean existsByNombreIgnoreCase(String nombre);
}
