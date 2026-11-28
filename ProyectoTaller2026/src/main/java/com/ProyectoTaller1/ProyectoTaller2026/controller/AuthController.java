package com.ProyectoTaller1.ProyectoTaller2026.controller;


import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import com.ProyectoTaller1.ProyectoTaller2026.model.PersonasModel;
import com.ProyectoTaller1.ProyectoTaller2026.model.UsuarioModel;
import com.ProyectoTaller1.ProyectoTaller2026.model.dto.AuthResponseDTO;
import com.ProyectoTaller1.ProyectoTaller2026.model.dto.LoginRequestDTO;
import com.ProyectoTaller1.ProyectoTaller2026.repository.PersonasRepo;
import com.ProyectoTaller1.ProyectoTaller2026.repository.UsuarioRepo;
import com.ProyectoTaller1.ProyectoTaller2026.security.jwt.JwtUtils;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private UsuarioRepo usuarioRepo;
    @Autowired
    private PersonasRepo personasRepo;
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtils jwtUtils;

    @PostMapping("/login")
    public ResponseEntity<AuthResponseDTO> login(@Valid @RequestBody LoginRequestDTO loginDTO) {
        
    	
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(loginDTO.getLogin(), loginDTO.getPassword())
            );
            
            String token = jwtUtils.generateToken(authentication.getName());
            
            UsuarioModel usuario = usuarioRepo.findByLogin(loginDTO.getLogin()).orElseThrow();
            PersonasModel persona = usuario.getPersona();
            
            String nombreCompleto = persona.getNombre() + " " + 
                    (persona.getAp() != null ? persona.getAp() : "") + " " + 
                    (persona.getAm() != null ? persona.getAm() : "");
            String fec = LocalDate.now().format(DateTimeFormatter.ISO_DATE);
			AuthResponseDTO response = AuthResponseDTO.builder()
                    .username(authentication.getName())
                    .nombre(nombreCompleto)
                    .message("Inicio de sesión exitoso.")
                    .jwt(token)
                    .status(true)
                    .foto(persona.getFoto())
                    .codper(persona.getCodper())
                    .fecha(fec)
                    .build();
			
            return ResponseEntity.ok(response);

        
        
    }

    
}