package com.example.gestionusuarios.Service;
import com.example.gestionusuarios.Model.Usuario;
import com.example.gestionusuarios.Repository.UsuarioRepository;

import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class GestionUsuarios {

    private final UsuarioRepository UsuarioRepository;

    public GestionUsuarios(UsuarioRepository UsuarioRepository) {
        this.UsuarioRepository = UsuarioRepository;
    }

    public List<Usuario> listar() {
        return UsuarioRepository.findAll();
    }

    public Optional<Usuario> buscar(String dni) {
        return UsuarioRepository.findById(dni.toUpperCase());
    }

    public Usuario guardar(Usuario usuario) {
        return UsuarioRepository.save(usuario);
    }

    public boolean eliminar(String dni) {
        UsuarioRepository.deleteById(dni.toUpperCase());
        return false;
    }

    public Optional<Usuario> sumarPuntos(String dni, int Puntos) {
        return buscar(dni).map(usuario -> {
            long total = (long) usuario.getPuntosE() + Puntos;
            usuario.setPuntosE((int) Math.min(total, 1_000_000));
            return UsuarioRepository.save(usuario);
        });
    }
}

