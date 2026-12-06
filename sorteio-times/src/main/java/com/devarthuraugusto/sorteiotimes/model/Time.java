package com.devarthuraugusto.sorteiotimes.model;

import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;

public class Time {
    //region Attributes
    private String nome;
    private final LinkedList<Atleta> atletas;
    //endregion

    //region Constructor
    public Time(String nome){
        this.nome = nome;
        atletas = new LinkedList<>();
    }
    //endregion

    //region Methods
    public String getNome() {
        return nome;
    }

    public void adicionarAtleta(Atleta atleta) {
        atletas.add(Objects.requireNonNull(atleta, "O atleta não pode ser nulo."));
    }

    public void limparAtletas() {
        atletas.clear();
    }

    public int getQuantidadeAtletas() {
        return atletas.size();
    }

    public int getSomaCoeficientes() {
        return atletas.stream()
                .filter(AtletaRankeado.class::isInstance)
                .map(AtletaRankeado.class::cast)
                .mapToInt(AtletaRankeado::getCoeficiente)
                .sum();
    }

    public List<Atleta> getAtletas() {
        return Collections.unmodifiableList(atletas);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        int somaCoeficientes = getSomaCoeficientes();
        if (somaCoeficientes > 0) {
            sb.append(nome).append(" (CIR total: ").append(somaCoeficientes).append(")\n");
        } else {
            sb.append(nome).append("\n");
        }
        for (Atleta atleta : atletas) {
            sb.append("  - ").append(atleta).append('\n');
        }
        return sb.toString();
    }
    //endregion
}
