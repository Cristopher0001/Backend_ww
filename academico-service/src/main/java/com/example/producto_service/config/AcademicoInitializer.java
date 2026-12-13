package com.example.producto_service.config;

import com.example.producto_service.model.Asignatura;
import com.example.producto_service.repository.AsignaturaRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AcademicoInitializer {

    @Bean
    CommandLineRunner cargarAsignaturasIniciales(AsignaturaRepository repo) {
        return args -> {
            if (repo.count() == 0) {
                repo.save(new Asignatura("MAT-2M", "Matemáticas", "2° Medio A", "Prof. Carlos Muñoz", 6));
                repo.save(new Asignatura("LEN-2M", "Lengua y Literatura", "2° Medio A", "Prof. Daniela Soto", 6));
                repo.save(new Asignatura("HIS-2M", "Historia y Ciencias Sociales", "2° Medio A", "Prof. Andrés Vera", 4));
                repo.save(new Asignatura("CIE-2M", "Ciencias Naturales", "2° Medio A", "Prof. Sofía Rojas", 4));
                repo.save(new Asignatura("ING-2M", "Inglés Comunicativo", "2° Medio A", "Prof. Carlos Muñoz", 3));
            }
        };
    }
}