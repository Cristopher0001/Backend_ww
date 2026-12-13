package com.example.producto_service.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "progreso_estudiantes")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Progreso {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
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
}