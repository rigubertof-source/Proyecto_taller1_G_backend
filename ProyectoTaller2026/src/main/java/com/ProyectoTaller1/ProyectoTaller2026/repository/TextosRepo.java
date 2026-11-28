package com.ProyectoTaller1.ProyectoTaller2026.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.ProyectoTaller1.ProyectoTaller2026.model.TextosModel;

public interface TextosRepo extends JpaRepository<TextosModel, Integer>{
	@Query(
		    value = "SELECT DISTINCT t.* FROM textos t " +
		            "LEFT JOIN escriben e ON t.codt = e.codt " +
		            "LEFT JOIN autores a ON e.coda = a.coda " +
		            "WHERE UPPER(t.titulo) LIKE UPPER('%' || :buscar || '%') " +
		            "OR UPPER(a.nombre) LIKE UPPER('%' || :buscar || '%') " +
		            "OR UPPER(a.ap) LIKE UPPER('%' || :buscar || '%') " +
		            "OR UPPER(a.am) LIKE UPPER('%' || :buscar || '%')",
		    nativeQuery = true
		)
		List<TextosModel> listaDeTextosPorTituloOAutor(@Param("buscar") String buscar);

    Optional<TextosModel> findByIsbn(String isbn);

    // Verificar si ya existe un ISBN
    boolean existsByIsbn(String isbn);

    // Verificar si ya existe un título (case-insensitive)
    boolean existsByTituloIgnoreCase(String titulo);

    // Filtrar por área
    @Query(
        value = "SELECT * FROM textos t WHERE t.coda = :coda",
        nativeQuery = true
    )
    List<TextosModel> listaDeTextosXArea(@Param("coda") int coda);

    // Filtrar por editorial
    @Query(
        value = "SELECT * FROM textos t WHERE t.code = :code",
        nativeQuery = true
    )
    List<TextosModel> listaDeTextosXEditorial(@Param("code") int code);

    // Filtrar por rango de fechas de publicación
    @Query(
        value = "SELECT * FROM textos t " +
                "WHERE t.fechapub BETWEEN :fechaIni AND :fechaFin",
        nativeQuery = true
    )
    List<TextosModel> listaDeTextosXFechas(
        @Param("fechaIni") java.time.LocalDate fechaIni,
        @Param("fechaFin") java.time.LocalDate fechaFin
    );
    @Query(
    	    value = "SELECT t.* FROM textos t " +
    	            "INNER JOIN tipotex tx ON t.codt = tx.codt " +
    	            "WHERE tx.codtipo = :codtipo",
    	    nativeQuery = true
    	)
    	List<TextosModel> listaDeTextosXTipo(@Param("codtipo") int codtipo);
}
