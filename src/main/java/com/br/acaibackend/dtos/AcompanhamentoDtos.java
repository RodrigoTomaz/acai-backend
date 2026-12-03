package com.br.acaibackend.dtos;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;
import java.util.UUID;

public class AcompanhamentoDtos {
    public record Requisicao(
            @NotNull
            String nome,

            @NotNull
            @PositiveOrZero(message = "O preço não pode ser menor que zero!")
            BigDecimal preco
    ) { }

    public record Resposta(
            UUID publicId,
            String nome,
            BigDecimal preco
    ) { }

    public record AcompanhamentoCatalogo(
            UUID publicId,
            String nome,
            BigDecimal preco
    ) { }
}
