package com.devarthuraugusto.sorteiotimes.model;

import java.util.Collections;

public class PeladaRandom extends Pelada {

    public PeladaRandom() {
        super();
    }

    @Override
    public void sortear() {

        validarSorteio();

        for (Time time : times) {
            time.limparAtletas();
        }

        Collections.shuffle(atletas);

        for (int i = 0; i < atletas.size(); i++) {
            Time timeAtual = times.get(i % times.size());
            timeAtual.adicionarAtleta(atletas.get(i));
        }
    }

    @Override
    public boolean ehRankeada() {
        return false;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Lista de times:\n");
        for(Time time : times){
            sb.append(time.toString());
            sb.append("\n");
        }
        return sb.toString();
    }
}
