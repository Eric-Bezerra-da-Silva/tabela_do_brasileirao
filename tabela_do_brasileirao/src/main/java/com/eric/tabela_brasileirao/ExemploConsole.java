package com.eric.tabela_brasileirao;

import com.eric.tabela_brasileirao.model.Campeonato;
import com.eric.tabela_brasileirao.model.Time;

import java.util.List;


public class ExemploConsole {

    public static void main(String[] args) {
        Campeonato campeonato = new Campeonato();

        Time fortaleza = new Time(1, "Fortaleza");
        Time ceara = new Time(2, "Ceará");
        Time flamengo = new Time(3, "Flamengo");
        Time palmeiras = new Time(4, "Palmeiras");

        campeonato.adicionarTime(fortaleza);
        campeonato.adicionarTime(ceara);
        campeonato.adicionarTime(flamengo);
        campeonato.adicionarTime(palmeiras);

        System.out.println("=== Partidas ===");
        System.out.println(campeonato.registrarPartida(fortaleza, ceara, 2, 1));
        System.out.println(campeonato.registrarPartida(flamengo, palmeiras, 1, 1));
        System.out.println(campeonato.registrarPartida(palmeiras, fortaleza, 0, 3));
        System.out.println(campeonato.registrarPartida(ceara, flamengo, 2, 2));

        System.out.println();
        exibirClassificacao(campeonato.getClassificacao());
    }

    private static void exibirClassificacao(List<Time> classificacao) {
        System.out.println("=== Classificação ===");
        System.out.printf("%-3s %-12s %3s %3s %3s %3s %3s %3s %4s%n",
                "#", "Time", "P", "J", "V", "E", "D", "GP", "SG");

        int posicao = 1;
        for (Time t : classificacao) {
            System.out.printf("%-3d %-12s %3d %3d %3d %3d %3d %3d %+4d%n",
                    posicao++, t.getNome(), t.getPontos(), t.getJogos(), t.getVitorias(),
                    t.getEmpates(), t.getDerrotas(), t.getGolsMarcados(), t.getSaldoDeGols());
        }
    }
}
