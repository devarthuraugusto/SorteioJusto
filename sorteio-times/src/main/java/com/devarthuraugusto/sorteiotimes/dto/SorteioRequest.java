package com.devarthuraugusto.sorteiotimes.dto;

import java.util.List;

import com.devarthuraugusto.sorteiotimes.model.ERank;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

public record SorteioRequest(
        @NotNull(message = "Escolha o modo de sorteio.") Modo modo,
        @NotNull(message = "Informe a quantidade de times.")
        @Min(value = 2, message = "Informe pelo menos dois times.") Integer quantidadeTimes,
        @NotEmpty(message = "Cadastre os atletas.")
        List<@NotNull(message = "Informe os dados de cada atleta.") @Valid AtletaEntrada> atletas
) {
    public enum Modo {
        RANKEADO, ALEATORIO
    }

    public record AtletaEntrada(
            @NotBlank(message = "Informe o nome de cada atleta.") String nome,
            ERank rank
    ) {}
}
