package com.eric.tabela_brasileirao.model;


public class Partida {

    private final Time mandante;
    private final Time visitante;
    private final int golsMandante;
    private final int golsVisitante;

    public Partida(Time mandante, Time visitante, int golsMandante, int golsVisitante) {
        if (mandante == null || visitante == null) {
            throw new IllegalArgumentException("A partida precisa de dois times");
        }
        if (mandante.equals(visitante)) {
            throw new IllegalArgumentException("Um time não pode jogar contra ele mesmo");
        }
        if (golsMandante < 0 || golsVisitante < 0) {
            throw new IllegalArgumentException("Gols não podem ser negativos");
        }
        this.mandante = mandante;
        this.visitante = visitante;
        this.golsMandante = golsMandante;
        this.golsVisitante = golsVisitante;
    }

    public Time getMandante() {
        return mandante;
    }

    public Time getVisitante() {
        return visitante;
    }

    public int getGolsMandante() {
        return golsMandante;
    }

    public int getGolsVisitante() {
        return golsVisitante;
    }

    @Override
    public String toString() {
        return mandante.getNome() + " " + golsMandante + " x " + golsVisitante + " " + visitante.getNome();
    }
}
