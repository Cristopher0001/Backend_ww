package com.example.producto_service.service;

import org.springframework.stereotype.Service;
import com.example.producto_service.model.Progreso;
import com.example.producto_service.repository.ProgresoRepository;
import java.util.List;
import java.util.Optional;

@Service
public class ProgresoService {

    private final ProgresoRepository progresoRepository;

    public ProgresoService(ProgresoRepository progresoRepository) {
        this.progresoRepository = progresoRepository;
    }

    public Progreso guardar(Progreso progreso) {
        return progresoRepository.save(progreso);
    }

    public List<Progreso> listar() {
        return progresoRepository.findAll();
    }

    public Optional<Progreso> buscarPorId(Long id) {
        return progresoRepository.findById(id);
    }

    public Progreso actualizar(Long id, Progreso datosActualizados) {
        return progresoRepository.findById(id).map(existente -> {
            existente.setObservacionDocente(datosActualizados.getObservacionDocente());
            existente.setValidadoPorDocente(datosActualizados.getValidadoPorDocente());
            existente.setPuntajeObtenido(datosActualizados.getPuntajeObtenido());
            existente.setPorcentajeAvance(datosActualizados.getPorcentajeAvance());
            return progresoRepository.save(existente);
        }).orElseThrow(() -> new RuntimeException("Progreso no encontrado con ID: " + id));
    }

    public void eliminar(Long id) {
        progresoRepository.deleteById(id);
    }
}