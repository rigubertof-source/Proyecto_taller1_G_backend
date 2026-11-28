package com.ProyectoTaller1.ProyectoTaller2026.security.services;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.ProyectoTaller1.ProyectoTaller2026.repository.UsuarioRepo;


@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    @Autowired
    private UsuarioRepo usuarioRepo;

    @Override
    public UserDetails loadUserByUsername(String login) throws UsernameNotFoundException {
        return usuarioRepo.findByLogin(login)
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado con el username: " + login));
    }
}