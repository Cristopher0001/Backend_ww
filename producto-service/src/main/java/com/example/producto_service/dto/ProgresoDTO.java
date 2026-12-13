package com.example.producto_service.dto;

import com.example.producto_service.model.Progreso;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProgresoDTO {
    private Long id;
    private String estudianteFicticio;
    private String codigoOa;
    private String tituloOa;
    private String asignatura;
    private Integer intentoNumero;
    private Integer puntajeObtenido;
    private Integer puntajeTotal;
    private Integer porcentajeAvance;
    private String detalleRespuestas;
    private String marcaTiempo;
    private String observacionDocente;
    private Boolean validadoPorDocente;
    private String evidenciaFotoUri;

    public Progreso toModel() {
        return new Progreso(
            id, estudianteFicticio, codigoOa, tituloOa, asignatura,
            intentoNumero, puntajeObtenido, puntajeTotal, porcentajeAvance,
            detalleRespuestas, marcaTiempo, observacionDocente, validadoPorDocente,
            evidenciaFotoUri
        );
    }

    public static ProgresoDTO fromModel(Progreso p) {
        if (p == null) return null;
        return new ProgresoDTO(
            p.getId(), p.getEstudianteFicticio(), p.getCodigoOa(), p.getTituloOa(),
            p.getAsignatura(), p.getIntentoNumero(), p.getPuntajeObtenido(),
            p.getPuntajeTotal(), p.getPorcentajeAvance(), p.getDetalleRespuestas(),
            p.getMarcaTiempo(), p.getObservacionDocente(), p.getValidadoPorDocente(),
            p.getEvidenciaFotoUri()
        );
    }
}