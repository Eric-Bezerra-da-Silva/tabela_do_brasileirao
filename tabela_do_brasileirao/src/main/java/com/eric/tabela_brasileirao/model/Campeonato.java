package com.eric.tabela_brasileirao.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;


public class Campeonato {


    private static final Comparator<Time> ORDEM_DA_CLASSIFICACAO = Comparator
            .comparingInt(Time::getPontos).reversed()
            .thenComparing(Comparator.comparingInt(Time::getVitorias).reversed())
            .thenComparing(Comparator.comparingInt(Time::getSaldoDeGols).reversed())
            .thenComparing(Comparator.comparingInt(Time::getGolsMarcados).reversed())
            .thenComparing(Time::getNome, String.CASE_INSENSITIVE_ORDER);

    private final List<Time> times = new ArrayList<>();
    private final List<Partida> partidas = new ArrayList<>();

    public void adicionarTime(Time novo) {
        if (novo == null) {
            throw new IllegalArgumentException("O time não pode ser nulo");
        }
        for (Time existente : times) {
            if (existente.equals(novo)) {
                throw new IllegalArgumentException("Já existe um time com o id " + novo.getId());
            }
            if (existente.getNome().equalsIgnoreCase(novo.getNome())) {
                throw new IllegalArgumentException("Já existe um time chamado " + novo.getNome());
            }
        }
        times.add(novo);
    }

    public Partida registrarPartida(Time mandante, Time visitante, int golsMandante, int golsVisitante){
        Partida partida = new Partida(mandante, visitante, golsMandante, golsVisitante);

        if (!times.contains(mandante) || !times.contains(visitante)) {
            throw new IllegalArgumentException("Os dois times precisam estar cadastrados no campeonato");
        }

        mandante.registrarPartida(golsMandante, golsVisitante);
        visitante.registrarPartida(golsVisitante, golsMandante);
        partidas.add(partida);
        return partida;
    }

    public List<Time> getClassificacao() {
        List<Time> copia = new ArrayList<>(times);
        copia.sort(ORDEM_DA_CLASSIFICACAO);
        return Collections.unmodifiableList(copia);
    }

    public List<Time> getTimes() {
        return Collections.unmodifiableList(times);
    }

    public List<Partida> getPartidas() {
        return Collections.unmodifiableList(partidas);
    }
}
