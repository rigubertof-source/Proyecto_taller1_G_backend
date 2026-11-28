package com.ProyectoTaller1.ProyectoTaller2026.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.ProyectoTaller1.ProyectoTaller2026.model.PersonasModel;

public interface PersonasRepo extends JpaRepository<PersonasModel, Integer> {
	@Query(
		    value = "SELECT * FROM personas"
		    		+ " i WHERE UPPER(i.nombre || i.ap || i.am) LIKE UPPER('%' || :buscar || '%')",
		    nativeQuery = true
		)
		List<PersonasModel> listaDePesonasQuery(@Param("buscar") String buscar);
	@Query(
			value = "SELECT DISTINCT u.codper FROM usuarios u",
			nativeQuery = true)
	List<Integer> codperConUsuario();
	@Query(
		    value = "SELECT * FROM personas " +
		            "i WHERE i.estado = :xestado",
		    nativeQuery = true
		)
		List<PersonasModel> listaDePersonasXestado(
		    @Param("xestado") int xestado
		);
	@Query(
		    value = "SELECT * FROM personas " +
		            "i WHERE i.tipoper = :xtipo",
		    nativeQuery = true
		)
		List<PersonasModel> listaDePersonasXtipo(
		    @Param("xtipo") String xestado
		);
	boolean existsByDatos_Ci(int ci);
	boolean existsByDatos_CiAndCodperNot(int ci, Integer codper);

	boolean existsByNombreIgnoreCaseAndApIgnoreCaseAndAmIgnoreCase(String nombre, String ap, String am);
	boolean existsByNombreIgnoreCaseAndApIgnoreCaseAndAmIgnoreCaseAndCodperNot(
	        String nombre, String ap, String am, Integer codper);

	@Query("select count(t) > 0 from TelefonoModel t "
	     + "where t.id.numero = :numero and t.id.codper <> :codper")
	boolean telefonoUsadoPorOtra(@Param("numero") String numero, @Param("codper") int codper);
}
