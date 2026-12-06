package com.devarthuraugusto.sorteiotimes.model;

import java.util.Objects;

public class AtletaRankeado extends Atleta {

    //region Attributes
    private final ERank rank;
    //endregion

    //region Constructor
    public AtletaRankeado(String nome, ERank rank) {
        super(nome);
        this.rank = Objects.requireNonNull(rank, "O rank não pode ser nulo.");
    }

    public AtletaRankeado(String nome, String rank) {
        super(nome);
        if (rank == null || rank.isBlank()) {
            throw new IllegalArgumentException("O rank não pode ser nulo ou vazio.");
        }
        try {
            this.rank = ERank.valueOf(rank.trim().toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Rank inválido: " + rank + ". Valores permitidos: A, B, C, D.");
        }
    }
    //endregion

    //region Methods
    public ERank getRank() {
        return rank;
    }

    public int getCoeficiente() {
        return rank.getCir();
    }

    public int coeficiente() {
        return getCoeficiente();
    }

    @Override
    public String toString() {
        return String.format("%s (Rank %s, CIR %d)", getNome(), rank, getCoeficiente());
    }
    //endregion
}