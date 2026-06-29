package com.exemplo.obra.service;

import com.exemplo.obra.model.Aresta;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ServicosMateriaisTest {

    @Test
    void concretoDeveSomarVolumeDasArestas() {
        Aresta a1 = novaAresta(5.0, 3.0, 0.2);
        Aresta a2 = novaAresta(3.0, 3.0, 0.2);
        ConcretoService service = new ConcretoService();

        double volume = service.calcularVolume(List.of(a1, a2), 3.0);

        assertEquals(4.8, volume, 0.001);
    }

    @Test
    void tijolosDevemSerArredondadosParaCima() {
        Aresta a1 = novaAresta(5.0, 3.0, 0.2);
        Aresta a2 = novaAresta(3.0, 3.0, 0.2);
        TijoloService service = new TijoloService();

        int quantidade = service.calcularQuantidade(List.of(a1, a2), 0.19, 0.39);

        assertEquals(324, quantidade);
    }

    private Aresta novaAresta(double comprimento, double altura, double espessura) {
        Aresta aresta = new Aresta();
        aresta.setComprimento(comprimento);
        aresta.setAltura(altura);
        aresta.setEspessura(espessura);
        return aresta;
    }
}
