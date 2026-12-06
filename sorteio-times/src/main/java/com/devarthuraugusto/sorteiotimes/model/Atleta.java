package com.devarthuraugusto.sorteiotimes.model;

public class Atleta {

    //region Attributes
    private final String nome;
    //endregion

    //region Constructor
    public Atleta(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("O nome do atleta não pode ser vazio.");
        }
        this.nome = nome.trim();
    }
    //endregion

    //region Methods
    public String getNome() {
        return nome;
    }

    @Override
    public String toString() {
        return nome;
    }
    //endregion
}
