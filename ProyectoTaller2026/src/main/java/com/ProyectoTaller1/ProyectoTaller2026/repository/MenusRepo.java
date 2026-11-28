package com.ProyectoTaller1.ProyectoTaller2026.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.ProyectoTaller1.ProyectoTaller2026.model.MenusModel;

public interface MenusRepo extends JpaRepository<MenusModel, Integer>{
	@Query(value = "SELECT * FROM menus m WHERE UPPER(m.nombre) LIKE UPPER('%' || :buscar || '%')",
	           nativeQuery = true)
	    List<MenusModel> listaDeMenusQuery(@Param("buscar") String buscar);

	    @Query(value = "SELECT * FROM menus m WHERE m.estado = :xestado",
	           nativeQuery = true)
	    List<MenusModel> listaDeMenusXestado(@Param("xestado") int xestado);

	    boolean existsByNombreIgnoreCase(String nombre);
}
