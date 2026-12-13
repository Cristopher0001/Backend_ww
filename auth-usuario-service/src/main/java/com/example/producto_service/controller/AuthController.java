package com.example.producto_service.controller;

import com.example.producto_service.model.Usuario;
import com.example.producto_service.repository.UsuarioRepository;
import com.example.producto_service.security.JwtUtil;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    private final JwtUtil jwtUtil;
    private final UsuarioRepository usuarioRepository;

    public AuthController(JwtUtil jwtUtil, UsuarioRepository usuarioRepository) {
        this.jwtUtil = jwtUtil;
        this.usuarioRepository = usuarioRepository;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> credenciales) {
        String username = credenciales.getOrDefault("username", "").trim();
        String password = credenciales.getOrDefault("password", "").trim();

        Optional<Usuario> userOpt = usuarioRepository.findByUsername(username);
        if (userOpt.isPresent() && userOpt.get().getPassword().equals(password)) {
            Usuario u = userOpt.get();
            String token = jwtUtil.generarToken(u.getUsername());
            return ResponseEntity.ok(Map.of(
                    "token", token,
                    "type", "Bearer",
                    "id", u.getId(),
                    "username", u.getUsername(),
                    "nombreCompleto", u.getNombreCompleto(),
                    "email", u.getEmail(),
                    "rol", u.getRol(),
                    "cursoAsignado", u.getCursoAsignado() != null ? u.getCursoAsignado() : "2° Medio A",
                    "fotoUri", u.getFotoUri() != null ? u.getFotoUri() : ""
            ));
        }

        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(Map.of("error", "Usuario o contraseña incorrectos"));
    }

    @PostMapping("/registro")
    public ResponseEntity<?> registrar(@RequestBody Usuario nuevo) {
        if (nuevo.getUsername() == null || nuevo.getUsername().isBlank() ||
            nuevo.getPassword() == null || nuevo.getPassword().isBlank() ||
            nuevo.getEmail() == null || nuevo.getEmail().isBlank()) {
            return ResponseEntity.badRequest().body(Map.of("error", "Todos los campos obligatorios deben completarse"));
        }

        if (usuarioRepository.existsByUsername(nuevo.getUsername())) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("error", "El nombre de usuario ya existe"));
        }

        if (usuarioRepository.existsByEmail(nuevo.getEmail())) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("error", "El correo ya está registrado"));
        }

        if (nuevo.getRol() == null || nuevo.getRol().isBlank()) {
            nuevo.setRol("ESTUDIANTE");
        }
        if (nuevo.getNombreCompleto() == null || nuevo.getNombreCompleto().isBlank()) {
            nuevo.setNombreCompleto(nuevo.getUsername());
        }

        Usuario guardado = usuarioRepository.save(nuevo);
        return ResponseEntity.status(HttpStatus.CREATED).body(guardado);
    }

    @PostMapping("/recuperar-password")
    public ResponseEntity<?> recuperarPassword(@RequestBody Map<String, String> datos) {
        String email = datos.getOrDefault("email", "").trim();
        String nuevaPassword = datos.getOrDefault("nuevaPassword", "").trim();

        if (email.isBlank() || nuevaPassword.length() < 4) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", "Ingresa un correo válido y una contraseña de al menos 4 caracteres"));
        }

        Optional<Usuario> userOpt = usuarioRepository.findByEmail(email);
        if (userOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", "No existe una cuenta asociada a ese correo"));
        }

        Usuario u = userOpt.get();
        u.setPassword(nuevaPassword);
        usuarioRepository.save(u);

        return ResponseEntity.ok(Map.of("mensaje", "Contraseña actualizada correctamente para " + u.getUsername()));
    }
}