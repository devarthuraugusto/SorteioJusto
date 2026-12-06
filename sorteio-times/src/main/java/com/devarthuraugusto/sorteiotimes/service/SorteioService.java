package com.devarthuraugusto.sorteiotimes.service;

import com.devarthuraugusto.sorteiotimes.dto.SorteioRequest;
import com.devarthuraugusto.sorteiotimes.dto.SorteioResponse;
import com.devarthuraugusto.sorteiotimes.dto.SorteioResponse.AtletaResultado;
import com.devarthuraugusto.sorteiotimes.dto.SorteioResponse.TimeResultado;
import com.devarthuraugusto.sorteiotimes.model.Atleta;
import com.devarthuraugusto.sorteiotimes.model.AtletaRankeado;
import com.devarthuraugusto.sorteiotimes.model.Pelada;
import com.devarthuraugusto.sorteiotimes.model.PeladaJusta;
import com.devarthuraugusto.sorteiotimes.model.PeladaRandom;
import com.devarthuraugusto.sorteiotimes.model.Time;
import org.springframework.stereotype.Service;

@Service
public class SorteioService {
    public SorteioResponse sortear(SorteioRequest dados) {
        if (dados.quantidadeTimes() > dados.atletas().size()) {
            throw new IllegalArgumentException("Cadastre pelo menos um atleta por time.");
        }

        Pelada pelada = switch (dados.modo()) {
            case RANKEADO -> new PeladaJusta();
            case ALEATORIO -> new PeladaRandom();
        };

        for (int numero = 1; numero <= dados.quantidadeTimes(); numero++) {
            pelada.adicionarTime(new Time("Time " + numero));
        }

        for (var entrada : dados.atletas()) {
            if (pelada.ehRankeada()) {
                if (entrada.rank() == null) {
                    throw new IllegalArgumentException("Informe o rank de cada atleta.");
                }
                pelada.adicionarAtleta(new AtletaRankeado(entrada.nome(), entrada.rank()));
            } else {
                pelada.adicionarAtleta(new Atleta(entrada.nome()));
            }
        }

        pelada.sortear();
        return new SorteioResponse(pelada.getTimes().stream()
                .map(time -> new TimeResultado(
                        time.getNome(),
                        pelada.ehRankeada() ? time.getSomaCoeficientes() : null,
                        time.getAtletas().stream().map(this::resultadoAtleta).toList()))
                .toList());
    }

    private AtletaResultado resultadoAtleta(Atleta atleta) {
        if (atleta instanceof AtletaRankeado rankeado) {
            return new AtletaResultado(rankeado.getNome(), rankeado.getRank(), rankeado.getCoeficiente());
        }
        return new AtletaResultado(atleta.getNome(), null, null);
    }
}
