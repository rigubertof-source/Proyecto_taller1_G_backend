package com.ProyectoTaller1.ProyectoTaller2026.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ProyectoTaller1.ProyectoTaller2026.model.TelefonoModel;
import com.ProyectoTaller1.ProyectoTaller2026.model.TelefonoModelPK;
public interface TelefonoRepo extends JpaRepository<TelefonoModel, TelefonoModelPK> {
	List<TelefonoModel> findByPersona_Codper(Integer codper);
	
}
