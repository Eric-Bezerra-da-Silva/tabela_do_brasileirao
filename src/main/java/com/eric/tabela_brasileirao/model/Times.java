package com.eric.tabela_brasileirao.model;

public class Times {
    private long id;
    private int pontos;
    private String nome;

    private int vitorias;
    private int empates;
    private int derrotas;

    private int golsMarcados;
    private int golsSofridos;

    public Times(long id, String nome) {
        this.id = id;
        this.nome = nome;
    }


    public long getId() {
        return this.id;
    }

    public String getNome() {
        return this.nome;
    }

    public void registrarVitoria() {
        this.vitorias++;
        this.pontos += 3;
    }

    public void registrarEmpate() {
        this.empates++;
        this.pontos++;
    }

    public void registrarDerrota() {
        this.derrotas++;
    }


    public int getPontos() {
        return this.pontos;
    }

    public int getJogos() {
        return this.vitorias + this.empates + this.derrotas;
    }

    public int getVitorias() {
        return this.vitorias;
    }

    public int getEmpates() {
        return this.empates;
    }

    public int getDerrotas() {
        return this.derrotas;
    }


    public int getGolsMarcados() {
        return this.golsMarcados;
    }

    public int getGolsSofridos() {
        return this.golsSofridos;
    }

    public int getSaldoDeGols() {
        return this.golsMarcados - this.golsSofridos;
    }


    public void registrarGolsMarcados(int gols) {
        this.golsMarcados += gols;
    }

    public void registrarGolsSofridos(int gols) {
        this.golsSofridos += gols;
    }

    public void exibirStatus(){
        System.out.println("Nome do time:" + nome);
        System.out.println("Vitorias: " + vitorias);
        System.out.println("Empates: " + empates);
        System.out.println("Derrotas: " + derrotas);
        System.out.println("Gols Marcados: " + golsMarcados);
        System.out.println("Gols Sofridos: " + golsSofridos);
        System.out.println("Saldo de gols: " + getSaldoDeGols());
    }
}

