package com.devarthuraugusto.sorteiotimes.model;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

public abstract class Pelada {

    protected List<Atleta> atletas;
    protected List<Time> times;
    protected LocalDateTime dia;

    //region Constructor
    public Pelada() {
        this.dia = LocalDateTime.now();
        this.atletas = new LinkedList<>();
        this.times = new LinkedList<>();
    }
    //endregion

    public int adicionarTime(Time time) {
        if (time == null) {
            throw new IllegalArgumentException("Time não pode ser nulo.");
        }
        times.add(time);
        return times.size();
    }

    public int adicionarAtleta(Atleta atleta) {
        if (atleta == null) {
            throw new IllegalArgumentException("Atleta não pode ser nulo.");
        }
        atletas.add(atleta);
        return atletas.size();
    }

    public abstract void sortear();

    public int jogadoresPorTime() {
        if (times == null || times.isEmpty()) {
            return 0;
        }
        return atletas.size() / times.size();
    }

    protected void validarSorteio() {
        if (times == null || times.isEmpty()) {
            throw new IllegalStateException("Não há times cadastrados para realizar o sorteio.");
        }
        if (atletas == null || atletas.isEmpty()) {
            throw new IllegalStateException("Não há atletas cadastrados para realizar o sorteio.");
        }
    }

    public int qtdeTimes() {
        return times.size();
    }


    public List<Atleta> getAtletas() {
        return Collections.unmodifiableList(atletas);
    }

    public List<Time> getTimes() {
        return Collections.unmodifiableList(times);
    }

    public LocalDateTime getDia() {
        return dia;
    }

    public abstract boolean ehRankeada();

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("RESULTADO:");
        for (Time time : times) {
            sb.append(time.toString());
        }
        return sb.toString();
    }
}