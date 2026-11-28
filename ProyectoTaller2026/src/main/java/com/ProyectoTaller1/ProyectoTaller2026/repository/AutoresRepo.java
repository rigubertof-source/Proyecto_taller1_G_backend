package com.ProyectoTaller1.ProyectoTaller2026.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.ProyectoTaller1.ProyectoTaller2026.model.AutoresModel;

public interface AutoresRepo extends JpaRepository<AutoresModel, Integer> {
	@Query(value = "SELECT * FROM autores i WHERE UPPER(i.nombre) LIKE UPPER('%' || :buscar || '%') "
			+ "OR UPPER(i.ap) LIKE UPPER('%' || :buscar || '%') "
			+ "OR UPPER(i.am) LIKE UPPER('%' || :buscar || '%')", nativeQuery = true)
	List<AutoresModel> listaDeAutoresQuery(@Param("buscar") String buscar);

	@Query(value = "SELECT * FROM autores i WHERE i.estado = :xestado", nativeQuery = true)
	List<AutoresModel> listaDeAutoresXestado(@Param("xestado") int xestado);

	boolean existsByNombreIgnoreCaseAndApIgnoreCaseAndAmIgnoreCase(String nombre, String ap, String am);
	@Query("SELECT COUNT(a) > 0 FROM AutoresModel a " +
		       "WHERE UPPER(a.nombre) = UPPER(:nombre) " +
		       "AND UPPER(a.ap) = UPPER(:ap) " +
		       "AND UPPER(COALESCE(a.am, '')) = UPPER(COALESCE(:am, '')) " +
		       "AND a.coda <> :coda")
		boolean existeOtroAutor(
		    @Param("nombre") String nombre,
		    @Param("ap") String ap,
		    @Param("am") String am,
		    @Param("coda") int coda);
	@Query("SELECT COUNT(a) > 0 FROM AutoresModel a " +
		       "WHERE UPPER(a.nombre) = UPPER(:nombre) " +
		       "AND UPPER(a.ap) = UPPER(:ap) " +
		       "AND UPPER(COALESCE(a.am, '')) = UPPER(COALESCE(:am, ''))")
		boolean existeAutor(
		    @Param("nombre") String nombre,
		    @Param("ap") String ap,
		    @Param("am") String am);
}
