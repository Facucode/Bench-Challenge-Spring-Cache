package com.accenture.bench.controller;

import com.accenture.bench.model.Acreditacion;
import com.accenture.bench.model.AcreditacionRequest;
import com.accenture.bench.service.AcreditacionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/acreditaciones")
public class AcreditacionController {

    private final AcreditacionService service;

    public AcreditacionController(AcreditacionService service) {
        this.service = service;
    }

    @PostMapping
    public Acreditacion crear(@RequestBody AcreditacionRequest request) {
        return service.crear(request);
    }

    @GetMapping
    public List<Acreditacion> listar() {
        return service.listar();
    }
}