package com.exemplo.obra.entity;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

class ArestaEntityTest {

    @Test
    void deveCalcularAreaDaParedeSemAbertura() {
        ArestaEntity aresta = new ArestaEntity();
        aresta.setComprimento(4.0);
        aresta.setAltura(3.0);

        assertEquals(12.0, aresta.getAreaParede());
    }

    @Test
    void deveDescontarAreaDePortaOuJanela() {
        ArestaEntity aresta = new ArestaEntity();
        aresta.setComprimento(4.0);
        aresta.setAltura(3.0);
        aresta.setTemJanela(true);
        aresta.setAlturaAbertura(1.0);
        aresta.setLarguraAbertura(1.5);

        assertEquals(10.5, aresta.getAreaParede());
    }

    @Test
    void areaNuncaDeveFicarNegativa() {
        ArestaEntity aresta = new ArestaEntity();
        aresta.setComprimento(1.0);
        aresta.setAltura(1.0);
        aresta.setTemPorta(true);
        aresta.setAlturaAbertura(3.0);
        aresta.setLarguraAbertura(3.0);

        assertEquals(0.0, aresta.getAreaParede());
    }

    @Test
    void orcamentoDeveAdicionarArestaComRelacionamento() {
        Orcamento orcamento = new Orcamento();
        ArestaEntity aresta = new ArestaEntity();

        orcamento.adicionarAresta(aresta);

        assertEquals(1, orcamento.getArestas().size());
        assertSame(orcamento, aresta.getOrcamento());
    }
}
