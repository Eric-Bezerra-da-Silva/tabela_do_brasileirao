package com.eric.tabela_brasileirao.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CampeonatoTest {

    private Campeonato campeonato;
    private Time fortaleza;
    private Time ceara;
    private Time flamengo;

    @BeforeEach
    void preparar() {
        campeonato = new Campeonato();
        fortaleza = new Time(1, "Fortaleza");
        ceara = new Time(2, "Ceará");
        flamengo = new Time(3, "Flamengo");
        campeonato.adicionarTime(fortaleza);
        campeonato.adicionarTime(ceara);
        campeonato.adicionarTime(flamengo);
    }

    @Test
    void partidaAtualizaOsDoisTimes() {
        campeonato.registrarPartida(fortaleza, ceara, 2, 1);

        assertEquals(3, fortaleza.getPontos());
        assertEquals(0, ceara.getPontos());
        assertEquals(1, ceara.getDerrotas());
        assertEquals(1, campeonato.getPartidas().size());
    }

    @Test
    void empateDaUmPontoParaCadaLado() {
        campeonato.registrarPartida(fortaleza, ceara, 1, 1);

        assertEquals(1, fortaleza.getPontos());
        assertEquals(1, ceara.getPontos());
    }

    @Test
    void classificacaoOrdenaPorPontos() {
        campeonato.registrarPartida(ceara, fortaleza, 1, 0);   // Ceará 3 pts
        campeonato.registrarPartida(flamengo, fortaleza, 1, 1); // Flamengo 1, Fortaleza 1

        List<Time> tabela = campeonato.getClassificacao();

        assertEquals("Ceará", tabela.get(0).getNome());
        assertEquals(3, tabela.get(0).getPontos());
    }

    @Test
    void desempatePorVitoriasAntesDoSaldo() {
        Time palmeiras = new Time(4, "Palmeiras");
        campeonato.adicionarTime(palmeiras);

        // Fortaleza: ganha 1x0 e perde 0x3 -> 3 pontos, 1 vitória, saldo -2
        campeonato.registrarPartida(fortaleza, palmeiras, 1, 0);
        campeonato.registrarPartida(flamengo, fortaleza, 3, 0);

        // Ceará: três empates sem gols -> 3 pontos, 0 vitórias, saldo 0 (saldo MELHOR que o do Fortaleza)
        campeonato.registrarPartida(ceara, palmeiras, 0, 0);
        campeonato.registrarPartida(ceara, palmeiras, 0, 0);
        campeonato.registrarPartida(ceara, palmeiras, 0, 0);

        assertEquals(3, fortaleza.getPontos());
        assertEquals(3, ceara.getPontos());
        assertEquals(-2, fortaleza.getSaldoDeGols());
        assertEquals(0, ceara.getSaldoDeGols());

        List<Time> tabela = campeonato.getClassificacao();
        // Mesmos pontos: ter mais vitórias vale mais do que ter saldo melhor.
        assertEquals(true, tabela.indexOf(fortaleza) < tabela.indexOf(ceara));
    }

    @Test
    void desempatePorSaldoDeGols() {
        // Os dois ganham um jogo (3 pts, 1 vitória), mas Ceará ganha por mais gols.
        Time palmeiras = new Time(4, "Palmeiras");
        campeonato.adicionarTime(palmeiras);

        campeonato.registrarPartida(fortaleza, palmeiras, 1, 0); // saldo +1
        campeonato.registrarPartida(ceara, flamengo, 4, 0);      // saldo +4

        List<Time> tabela = campeonato.getClassificacao();
        assertEquals("Ceará", tabela.get(0).getNome());
        assertEquals("Fortaleza", tabela.get(1).getNome());
    }

    @Test
    void semJogosDesempataPeloNome() {
        List<Time> tabela = campeonato.getClassificacao();

        assertEquals("Ceará", tabela.get(0).getNome());
        assertEquals("Flamengo", tabela.get(1).getNome());
        assertEquals("Fortaleza", tabela.get(2).getNome());
    }

    @Test
    void naoPermiteTimeRepetido() {
        assertThrows(IllegalArgumentException.class, () -> campeonato.adicionarTime(new Time(1, "Outro")));
        assertThrows(IllegalArgumentException.class, () -> campeonato.adicionarTime(new Time(9, "fortaleza")));
        assertThrows(IllegalArgumentException.class, () -> campeonato.adicionarTime(null));
    }

    @Test
    void naoAceitaPartidaComTimeDeFora() {
        Time forasteiro = new Time(99, "Forasteiro");

        assertThrows(IllegalArgumentException.class,
                () -> campeonato.registrarPartida(fortaleza, forasteiro, 1, 0));
        assertEquals(0, fortaleza.getJogos()); // nada foi registrado
    }

    @Test
    void partidaInvalidaNaoMudaNada() {
        assertThrows(IllegalArgumentException.class,
                () -> campeonato.registrarPartida(fortaleza, ceara, -1, 0));

        assertEquals(0, fortaleza.getJogos());
        assertEquals(0, ceara.getJogos());
        assertEquals(0, campeonato.getPartidas().size());
    }

    @Test
    void classificacaoDevolvidaNaoPodeSerAlterada() {
        List<Time> tabela = campeonato.getClassificacao();

        assertThrows(UnsupportedOperationException.class, () -> tabela.remove(0));
    }
}
