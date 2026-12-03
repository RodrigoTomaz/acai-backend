package com.br.acaibackend.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;
import java.util.UUID;

public class ProdutoTamanhoDtos {
    public record Requisicao(
            @NotBlank
            String nome,
            @NotNull
            @PositiveOrZero
            BigDecimal preco,
            String descricao,
            @NotNull
            UUID produto
    ) { }

    public record Resposta(
            UUID publicId,
            String nome,
            BigDecimal preco,
            String descricao,
            UUID produto
    ) { }

    public record TamanhoCatalogo(
            UUID publicId,
            String nome,
            BigDecimal preco,
            String descricao
    ) { }
}
