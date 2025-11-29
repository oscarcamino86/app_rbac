package com.example.rbac.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
public class Matricula {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "matricula_id")
    private Long matriculaId;

    @Column(name = "estudiante_id", nullable = false)
    private Integer estudianteId;

    @Column(name = "seccion_id", nullable = false)
    private Integer seccionId;

    @Column(name = "fecha_matricula", nullable = false)
    private LocalDate fechaMatricula = LocalDate.now();

    @Column(name = "estado", nullable = false)
    private String estado = "PENDIENTE";

    @Column(name = "costo", nullable = false)
    private BigDecimal costo;

    @Column(name = "metodo_pago")
    private String metodoPago;

    @Column(name = "fecha_registro")
    private LocalDateTime fechaRegistro = LocalDateTime.now();
}
