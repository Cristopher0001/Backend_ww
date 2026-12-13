package com.example.producto_service.controller;

import com.example.producto_service.security.JwtUtil;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    private final JwtUtil jwtUtil;

    public AuthController(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> credenciales) {
        String usuario = credenciales.getOrDefault("username", "");
        String password = credenciales.getOrDefault("password", "");

        if ("admin".equals(usuario) && "1234".equals(password)) {
            String token = jwtUtil.generarToken(usuario);
            return ResponseEntity.ok(Map.of(
                "token", token,
                "type", "Bearer",
                "username", usuario
            ));
        }

        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(Map.of("error", "Credenciales incorrectas"));
    }
}