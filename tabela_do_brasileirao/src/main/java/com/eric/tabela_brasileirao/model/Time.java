package com.eric.tabela_brasileirao.model;


public class Time {

    private static final int PONTOS_POR_VITORIA = 3;
    private static final int PONTOS_POR_EMPATE = 1;

    private final long id;
    private final String nome;

    private int vitorias;
    private int empates;
    private int derrotas;
    private int golsMarcados;
    private int golsSofridos;

    public Time(long id, String nome) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("O nome do time não pode ser vazio");
        }
        this.id = id;
        this.nome = nome.trim();
    }


    public void registrarPartida(int golsPro, int golsContra) {
        if (golsPro < 0 || golsContra < 0) {
            throw new IllegalArgumentException("Gols não podem ser negativos");
        }

        this.golsMarcados += golsPro;
        this.golsSofridos += golsContra;

        if (golsPro > golsContra) {
            this.vitorias++;
        } else if (golsPro == golsContra) {
            this.empates++;
        } else {
            this.derrotas++;
        }
    }

    public long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public int getVitorias() {
        return vitorias;
    }

    public int getEmpates() {
        return empates;
    }

    public int getDerrotas() {
        return derrotas;
    }

    public int getGolsMarcados() {
        return golsMarcados;
    }

    public int getGolsSofridos() {
        return golsSofridos;
    }


    public int getPontos() {
        return vitorias * PONTOS_POR_VITORIA + empates * PONTOS_POR_EMPATE;
    }

    public int getJogos() {
        return vitorias + empates + derrotas;
    }

    public int getSaldoDeGols() {
        return golsMarcados - golsSofridos;
    }

    @Override
    public boolean equals(Object outro) {
        if (this == outro) return true;
        if (!(outro instanceof Time)) return false;
        return id == ((Time) outro).id;
    }

    @Override
    public int hashCode() {
        return Long.hashCode(id);
    }

    @Override
    public String toString() {
        return String.format("%s - %d pts (%d jogos, %dV %dE %dD, saldo %+d)",
                nome, getPontos(), getJogos(), vitorias, empates, derrotas, getSaldoDeGols());
    }
}
