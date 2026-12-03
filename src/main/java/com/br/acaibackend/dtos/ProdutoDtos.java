package com.br.acaibackend.dtos;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;
import java.util.List;
import java.util.Set;
import java.util.UUID;

public class ProdutoDtos {
    public record Requisicao(
            @NotNull
            String nome,
            @NotNull
            String subtitulo,
            @NotNull
            String descricao,
            @NotNull
            @PositiveOrZero
            BigDecimal precoBase,
            @NotNull
            String imagemUrl,
            @NotNull
            UUID categoria,
            @NotNull
            Set<UUID> acompanhamentos
    ) { }

    public record Resposta(
            UUID publicId,
            String nome,
            String subtitulo,
            String descricao,
            BigDecimal precoBase,
            String imagemUrl,
            CategoriaDtos.Resposta categoria,
            List<AcompanhamentoDtos.Resposta> acompanhamentos
    ) { }

    public record ProdutoCatalogo(
            UUID publicId,
            String nome,
            String subtitulo,
            String descricao,
            BigDecimal precoBase,
            String imagemUrl,
            UUID categoriaPublicId,
            String categoriaNome,
            List<ProdutoTamanhoDtos.TamanhoCatalogo> tamanhos,
            List<AcompanhamentoDtos.AcompanhamentoCatalogo> acompanhamentos
    ) {}
}
