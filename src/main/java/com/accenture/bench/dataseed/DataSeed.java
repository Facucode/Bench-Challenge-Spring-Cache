package com.accenture.bench.dataseed;

import com.accenture.bench.model.PuntoDeVenta;
import com.accenture.bench.service.PuntoDeVentaService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataSeed implements CommandLineRunner {

    private final PuntoDeVentaService service;

    public DataSeed(PuntoDeVentaService service) {
        this.service = service;
    }

    @Override
    public void run(String... args) {
        // Puntos de venta
        service.guardarPunto(new PuntoDeVenta(1L, "Sucursal Centro"));
        service.guardarPunto(new PuntoDeVenta(2L, "Sucursal Norte"));
        service.guardarPunto(new PuntoDeVenta(3L, "Sucursal Sur"));
        service.guardarPunto(new PuntoDeVenta(4L, "Sucursal Oeste"));
        service.guardarPunto(new PuntoDeVenta(5L, "Sucursal Este"));
        service.guardarPunto(new PuntoDeVenta(6L, "Sucursal Cordoba"));
        service.guardarPunto(new PuntoDeVenta(7L, "Sucursal Rosario"));
        service.guardarPunto(new PuntoDeVenta(8L, "Sucursal Mendoza"));
        service.guardarPunto(new PuntoDeVenta(9L, "Sucursal Tucuman"));
        service.guardarPunto(new PuntoDeVenta(10L, "Sucursal La Plata"));

        // Costos iniciales
        service.agregarCosto(1L, 2L, 2);
        service.agregarCosto(1L, 3L, 3);
        service.agregarCosto(2L, 3L, 5);
        service.agregarCosto(2L, 4L, 10);
        service.agregarCosto(1L, 4L, 11);
        service.agregarCosto(4L, 5L, 5);
        service.agregarCosto(2L, 5L, 14);
        service.agregarCosto(6L, 7L, 32);
        service.agregarCosto(8L, 9L, 11);
        service.agregarCosto(10L, 7L, 5);
        service.agregarCosto(3L, 8L, 10);
        service.agregarCosto(5L, 8L, 30);
        service.agregarCosto(10L, 5L, 5);
        service.agregarCosto(4L, 6L, 6);
    }
}