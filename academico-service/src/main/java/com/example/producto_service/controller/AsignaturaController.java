package com.example.producto_service.controller;

import com.example.producto_service.model.Asignatura;
import com.example.producto_service.repository.AsignaturaRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/asignaturas")
@CrossOrigin(origins = "*")
public class AsignaturaController {

    private final AsignaturaRepository asignaturaRepository;

    public AsignaturaController(AsignaturaRepository asignaturaRepository) {
        this.asignaturaRepository = asignaturaRepository;
    }

    @GetMapping
    public List<Asignatura> listarTodas() {
        return asignaturaRepository.findAll();
    }

    @GetMapping("/curso/{curso}")
    public List<Asignatura> listarPorCurso(@PathVariable String curso) {
        return asignaturaRepository.findByCurso(curso);
    }

    @PostMapping
    public ResponseEntity<?> crearAsignatura(@RequestBody Asignatura nueva) {
        if (nueva.getNombre() == null || nueva.getNombre().isBlank() ||
            nueva.getCodigo() == null || nueva.getCodigo().isBlank()) {
            return ResponseEntity.badRequest().body(Map.of("error", "Código y nombre de asignatura son obligatorios"));
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(asignaturaRepository.save(nueva));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Asignatura> actualizar(@PathVariable Long id, @RequestBody Asignatura datos) {
        return asignaturaRepository.findById(id).map(a -> {
            a.setCodigo(datos.getCodigo());
            a.setNombre(datos.getNombre());
            a.setCurso(datos.getCurso());
            a.setDocenteResponsable(datos.getDocenteResponsable());
            a.setHorasSemanales(datos.getHorasSemanales());
            return ResponseEntity.ok(asignaturaRepository.save(a));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        if (!asignaturaRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        asignaturaRepository.deleteById(id);
        return ResponseEntity.ok(Map.of("mensaje", "Asignatura eliminada"));
    }
}