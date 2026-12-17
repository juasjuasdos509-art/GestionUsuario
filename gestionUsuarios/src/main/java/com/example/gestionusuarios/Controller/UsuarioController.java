package com.example.gestionusuarios.Controller;


import com.example.gestionusuarios.Model.Usuario;
import com.example.gestionusuarios.Service.GestionUsuarios;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/gestionUsuarios")
public class UsuarioController {

    private final GestionUsuarios GestionUsuarios;

    public UsuarioController(GestionUsuarios GestionUsuarios) {
        this.GestionUsuarios = GestionUsuarios;
    }

    @GetMapping
    public List<Usuario> listar() {
        return GestionUsuarios.listar();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Usuario> obtener(@PathVariable Long dni) {
        return GestionUsuarios.buscar(String.valueOf(dni))
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Usuario> crear(@Valid @RequestBody Usuario usuario) {
        Usuario creado = GestionUsuarios.guardar(usuario);
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long dni) {
        return GestionUsuarios.eliminar(String.valueOf(dni))
                ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();
    }


}