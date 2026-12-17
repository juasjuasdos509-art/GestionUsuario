package com.example.gestionusuarios.Repository;

import com.example.gestionusuarios.Model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario, String> {
}
