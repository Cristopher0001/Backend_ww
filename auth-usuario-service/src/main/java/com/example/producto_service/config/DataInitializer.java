package com.example.producto_service.config;

import com.example.producto_service.model.Usuario;
import com.example.producto_service.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner cargarUsuariosIniciales(UsuarioRepository repo) {
        return args -> {
            if (repo.count() == 0) {
                repo.save(new Usuario("admin", "Administrador General", "admin@mpaz.cl", "1234", "ADMIN", "Todos"));
                repo.save(new Usuario("utp", "Jefa de UTP Paz", "utp@mpaz.cl", "1234", "UTP", "2° Medio"));
                repo.save(new Usuario("docente", "Prof. Carlos Muñoz", "docente@mpaz.cl", "1234", "DOCENTE", "2° Medio A"));
                repo.save(new Usuario("estudiante", "Cristopher Alumno", "estudiante@mpaz.cl", "1234", "ESTUDIANTE", "2° Medio A"));
            }
        };
    }
}