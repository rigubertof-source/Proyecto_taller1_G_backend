package com.ProyectoTaller1.ProyectoTaller2026.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ProyectoTaller1.ProyectoTaller2026.model.UsuarioModel;



public interface UsuarioRepo extends JpaRepository<UsuarioModel, String> {
    
    Optional<UsuarioModel> findByLogin(String login);
    Optional<UsuarioModel> findByPersonaCodper(Integer codper);
    boolean existsByLogin(String login);
    
    
}
