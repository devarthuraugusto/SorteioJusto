package com.devarthuraugusto.sorteiotimes.dto;

import java.util.List;

import com.devarthuraugusto.sorteiotimes.model.ERank;

public record SorteioResponse(List<TimeResultado> times) {
    public record TimeResultado(String nome, Integer cirTotal, List<AtletaResultado> atletas) {}

    public record AtletaResultado(String nome, ERank rank, Integer cir) {}
}
