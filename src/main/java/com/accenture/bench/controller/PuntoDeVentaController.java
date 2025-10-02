package com.accenture.bench.controller;

import com.accenture.bench.model.PuntoDeVenta;
import com.accenture.bench.service.PuntoDeVentaService;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;

@RestController
@RequestMapping("/puntos")
public class PuntoDeVentaController {

    private final PuntoDeVentaService service;

    public PuntoDeVentaController(PuntoDeVentaService service) {
        this.service = service;
    }

    @GetMapping
    public Collection<PuntoDeVenta> listar() {
        return service.obtenerTodosPuntos();
    }

    @PostMapping
    public PuntoDeVenta crear(@RequestBody PuntoDeVenta pdv) {
        return service.guardarPunto(pdv);
    }

    @GetMapping("/{id}")
    public PuntoDeVenta obtener(@PathVariable Long id) {
        return service.obtenerPunto(id);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }
}

