package com.example.producto_service.controller;

import com.example.producto_service.model.Usuario;
import com.example.producto_service.repository.UsuarioRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/usuarios")
@CrossOrigin(origins = "*")
public class UsuarioController {

    private final UsuarioRepository usuarioRepository;

    public UsuarioController(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @GetMapping
    public List<Usuario> listarTodos() {
        return usuarioRepository.findAll();
    }

    @GetMapping("/rol/{rol}")
    public List<Usuario> listarPorRol(@PathVariable String rol) {
        return usuarioRepository.findByRol(rol.toUpperCase());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Usuario> obtenerPorId(@PathVariable Long id) {
        return usuarioRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizarPerfil(@PathVariable Long id, @RequestBody Usuario datos) {
        return usuarioRepository.findById(id).map(u -> {
            if (datos.getNombreCompleto() != null && !datos.getNombreCompleto().isBlank()) {
                u.setNombreCompleto(datos.getNombreCompleto());
            }
            if (datos.getEmail() != null && !datos.getEmail().isBlank()) {
                u.setEmail(datos.getEmail());
            }
            if (datos.getCursoAsignado() != null) {
                u.setCursoAsignado(datos.getCursoAsignado());
            }
            if (datos.getFotoUri() != null) {
                u.setFotoUri(datos.getFotoUri());
            }
            if (datos.getRol() != null && !datos.getRol().isBlank()) {
                u.setRol(datos.getRol().toUpperCase());
            }
            return ResponseEntity.ok(usuarioRepository.save(u));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminarUsuario(@PathVariable Long id) {
        if (!usuarioRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        usuarioRepository.deleteById(id);
        return ResponseEntity.ok(Map.of("mensaje", "Usuario eliminado correctamente"));
    }
}