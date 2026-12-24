package com.eric.tabela_brasileirao.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class PartidaTest {

    private final Time fortaleza = new Time(1, "Fortaleza");
    private final Time ceara = new Time(2, "Ceará");

    @Test
    void criaPartidaValida() {
        Partida partida = new Partida(fortaleza, ceara, 2, 1);

        assertEquals(fortaleza, partida.getMandante());
        assertEquals(ceara, partida.getVisitante());
        assertEquals("Fortaleza 2 x 1 Ceará", partida.toString());
    }

    @Test
    void timeNaoPodeJogarContraSiMesmo() {
        assertThrows(IllegalArgumentException.class, () -> new Partida(fortaleza, fortaleza, 1, 1));
    }

    @Test
    void exigeDoisTimes() {
        assertThrows(IllegalArgumentException.class, () -> new Partida(null, ceara, 1, 1));
        assertThrows(IllegalArgumentException.class, () -> new Partida(fortaleza, null, 1, 1));
    }

    @Test
    void golsNegativosSaoRejeitados() {
        assertThrows(IllegalArgumentException.class, () -> new Partida(fortaleza, ceara, -1, 0));
        assertThrows(IllegalArgumentException.class, () -> new Partida(fortaleza, ceara, 0, -1));
    }
}
