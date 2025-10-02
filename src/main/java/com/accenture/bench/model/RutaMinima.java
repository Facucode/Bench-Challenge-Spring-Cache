package com.accenture.bench.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.util.List;

@Data
@AllArgsConstructor
public class RutaMinima {
    private int costo;
    private List<String> camino;
}

