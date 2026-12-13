package com.example.producto_service.repository;

import com.example.producto_service.model.Asignatura;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AsignaturaRepository extends JpaRepository<Asignatura, Long> {
    List<Asignatura> findByCurso(String curso);
    List<Asignatura> findByDocenteResponsable(String docenteResponsable);
}