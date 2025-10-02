package com.accenture.bench.service;

import com.accenture.bench.model.PuntoDeVenta;
import com.accenture.bench.model.RutaMinima;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class PuntoDeVentaService {

    private final Map<Long, PuntoDeVenta> puntos = new HashMap<>();
    private final Map<Long, Map<Long, Integer>> costos = new HashMap<>();

    public PuntoDeVenta guardarPunto(PuntoDeVenta pdv) {
        puntos.put(pdv.getId(), pdv);
        return pdv;
    }

    public Collection<PuntoDeVenta> obtenerTodosPuntos() {
        return puntos.values();
    }

    public PuntoDeVenta obtenerPunto(Long id) {
        return puntos.get(id);
    }

    // Agregar costo
    public void agregarCosto(Long a, Long b, int costo) {
        if (costo < 0) throw new IllegalArgumentException("El costo no puede ser negativo");
        if (a.equals(b)) costo = 0;

        costos.putIfAbsent(a, new HashMap<>());
        costos.putIfAbsent(b, new HashMap<>());

        costos.get(a).put(b, costo);
        costos.get(b).put(a, costo);
    }

    // Remover costo
    public void removerCosto(Long a, Long b) {
        if (costos.containsKey(a)) costos.get(a).remove(b);
        if (costos.containsKey(b)) costos.get(b).remove(a);
    }

    // Consultar conexiones directas
    public Map<Long, Integer> obtenerConexiones(Long a) {
        return costos.getOrDefault(a, Map.of());
    }

    // Camino mínimo con Dijkstra
    public RutaMinima caminoMinimo(Long origen, Long destino) {
        Map<Long, Integer> dist = new HashMap<>();
        Map<Long, Long> previo = new HashMap<>();
        Set<Long> visitados = new HashSet<>();
        PriorityQueue<long[]> pq = new PriorityQueue<>(Comparator.comparingInt(x -> (int) x[1]));

        for (Long nodo : costos.keySet()) dist.put(nodo, Integer.MAX_VALUE);
        dist.put(origen, 0);
        pq.add(new long[]{origen, 0});

        while (!pq.isEmpty()) {
            long[] actual = pq.poll();
            Long nodo = actual[0];
            if (visitados.contains(nodo)) continue;
            visitados.add(nodo);

            for (Map.Entry<Long, Integer> vecino : costos.getOrDefault(nodo, Map.of()).entrySet()) {
                Long v = vecino.getKey();
                int peso = vecino.getValue();
                if (dist.get(nodo) + peso < dist.get(v)) {
                    dist.put(v, dist.get(nodo) + peso);
                    previo.put(v, nodo);
                    pq.add(new long[]{v, dist.get(v)});
                }
            }
        }

        if (!dist.containsKey(destino) || dist.get(destino) == Integer.MAX_VALUE) {
            return new RutaMinima(-1, List.of("Inalcanzable"));
        }

        List<Long> camino = new ArrayList<>();
        for (Long at = destino; at != null; at = previo.get(at)) {
            camino.add(at);
        }
        Collections.reverse(camino);

        List<String> nombres = camino.stream()
                .map(id -> puntos.get(id) != null ? puntos.get(id).getNombre() : id.toString())
                .toList();

        return new RutaMinima(dist.get(destino), nombres);
    }

    @CacheEvict(value = "puntos", key = "#id")
    public void eliminar(Long id) {
        puntos.remove(id);
    }
}
