package com.eric.tabela_brasileirao.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class TimeTest {

    @Test
    void timeNovoComecaZerado() {
        Time time = new Time(1, "Fortaleza");

        assertEquals(0, time.getPontos());
        assertEquals(0, time.getJogos());
        assertEquals(0, time.getSaldoDeGols());
    }

    @Test
    void vitoriaDaTresPontos() {
        Time time = new Time(1, "Fortaleza");

        time.registrarPartida(2, 0);

        assertEquals(3, time.getPontos());
        assertEquals(1, time.getVitorias());
        assertEquals(1, time.getJogos());
    }

    @Test
    void empateDaUmPonto() {
        Time time = new Time(1, "Fortaleza");

        time.registrarPartida(1, 1);

        assertEquals(1, time.getPontos());
        assertEquals(1, time.getEmpates());
    }

    @Test
    void derrotaNaoDaPonto() {
        Time time = new Time(1, "Fortaleza");

        time.registrarPartida(0, 3);

        assertEquals(0, time.getPontos());
        assertEquals(1, time.getDerrotas());
    }

    @Test
    void golsESaldoSaoSomadosAoLongoDosJogos() {
        Time time = new Time(1, "Fortaleza");

        time.registrarPartida(3, 1); // saldo +2
        time.registrarPartida(0, 2); // saldo -2

        assertEquals(3, time.getGolsMarcados());
        assertEquals(3, time.getGolsSofridos());
        assertEquals(0, time.getSaldoDeGols());
    }

    @Test
    void golsNegativosSaoRejeitados() {
        Time time = new Time(1, "Fortaleza");

        assertThrows(IllegalArgumentException.class, () -> time.registrarPartida(-1, 0));
        assertThrows(IllegalArgumentException.class, () -> time.registrarPartida(0, -1));
        assertEquals(0, time.getJogos()); // nada foi registrado
    }

    @Test
    void nomeVazioOuNuloEhRejeitado() {
        assertThrows(IllegalArgumentException.class, () -> new Time(1, null));
        assertThrows(IllegalArgumentException.class, () -> new Time(1, ""));
        assertThrows(IllegalArgumentException.class, () -> new Time(1, "   "));
    }

    @Test
    void nomeTemOsEspacosDasPontasRemovidos() {
        assertEquals("Fortaleza", new Time(1, "  Fortaleza ").getNome());
    }
}
