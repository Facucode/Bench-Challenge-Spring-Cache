package com.accenture.bench.model;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "acreditaciones")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Acreditacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Double importe;

    private Long puntoDeVentaId;

    private String puntoDeVentaNombre;

    private LocalDateTime fechaRecepcion;
}

