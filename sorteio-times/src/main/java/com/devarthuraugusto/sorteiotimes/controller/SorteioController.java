package com.devarthuraugusto.sorteiotimes.controller;

import java.util.Map;

import com.devarthuraugusto.sorteiotimes.dto.SorteioRequest;
import com.devarthuraugusto.sorteiotimes.dto.SorteioResponse;
import com.devarthuraugusto.sorteiotimes.service.SorteioService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/sorteios")
public class SorteioController {
    private final SorteioService service;

    public SorteioController(SorteioService service) {
        this.service = service;
    }

    @PostMapping
    public SorteioResponse sortear(@Valid @RequestBody SorteioRequest pedido) {
        return service.sortear(pedido);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String, String> regraInvalida(IllegalArgumentException erro) {
        return Map.of("mensagem", erro.getMessage());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String, String> campoInvalido(MethodArgumentNotValidException erro) {
        String mensagem = erro.getBindingResult().getAllErrors().getFirst().getDefaultMessage();
        return Map.of("mensagem", mensagem);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String, String> pedidoInvalido() {
        return Map.of("mensagem", "Confira o formato dos dados e os valores de modo e rank.");
    }
}
