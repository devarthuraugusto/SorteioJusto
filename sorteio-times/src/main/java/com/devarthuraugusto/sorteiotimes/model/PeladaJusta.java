package com.devarthuraugusto.sorteiotimes.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class PeladaJusta extends Pelada {

    public PeladaJusta() {
        super();
    }

    @Override
    /*Sorteia os times por meio de um snakesort pelo parametro do coeficiente de
    rendimento de cada, deixando todos os times nivelados*/
    public void sortear() {

        validarSorteio();

        for (Time time : times) {
            time.limparAtletas();
        }

        List<AtletaRankeado> atletasOrdenados = new ArrayList<>();
        for (Atleta atleta : atletas) {
            if (atleta instanceof AtletaRankeado atletaRankeado) {
                atletasOrdenados.add(atletaRankeado);
            } else {
                throw new IllegalStateException("Todos os atletas devem ser rankeados para uma Pelada Justa.");
            }
        }
        Collections.shuffle(atletasOrdenados);
        atletasOrdenados.sort(Comparator.comparingInt(AtletaRankeado::getCoeficiente));

        int numTimes = times.size();
        int timeIndex = 0;
        boolean forward = true;

        for (AtletaRankeado atleta : atletasOrdenados) {
            times.get(timeIndex).adicionarAtleta(atleta);
            if (numTimes > 1) {
                if (forward) {
                    if (timeIndex == numTimes - 1) {
                        forward = false;
                    } else {
                        timeIndex++;
                    }
                } else {
                    if (timeIndex == 0) {
                        forward = true;
                    } else {
                        timeIndex--;
                    }
                }
            }
        }
    }

    @Override
    public boolean ehRankeada() {
        return true;
    }
}
