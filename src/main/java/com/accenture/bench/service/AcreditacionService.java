package com.accenture.bench.service;

import com.accenture.bench.model.Acreditacion;
import com.accenture.bench.model.AcreditacionRequest;
import com.accenture.bench.model.PuntoDeVenta;
import com.accenture.bench.repository.AcreditacionRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AcreditacionService {

    private final AcreditacionRepository repository;
    private final PuntoDeVentaService puntoDeVentaService;

    public AcreditacionService(AcreditacionRepository repository,
                               PuntoDeVentaService puntoDeVentaService) {
        this.repository = repository;
        this.puntoDeVentaService = puntoDeVentaService;
    }

    public Acreditacion crear(AcreditacionRequest request) {
        // Buscar punto de venta en cache
        PuntoDeVenta pdv = puntoDeVentaService.obtenerPunto(request.getPuntoDeVentaId());

        if (pdv == null) {
            throw new IllegalArgumentException("El punto de venta no existe en cache");
        }

        Acreditacion acreditacion = Acreditacion.builder()
                .importe(request.getImporte())
                .puntoDeVentaId(pdv.getId())
                .puntoDeVentaNombre(pdv.getNombre())
                .fechaRecepcion(LocalDateTime.now())
                .build();

        return repository.save(acreditacion);
    }

    public List<Acreditacion> listar() {
        return repository.findAll();
    }
}