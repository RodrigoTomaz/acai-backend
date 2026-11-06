package com.br.acaibackend.dtos;

import jakarta.validation.constraints.NotEmpty;

import java.util.UUID;

public class CategoriaDtos {
    public record Requisicao(
                @NotEmpty
                String nome,
                @NotEmpty
                String imagemUrl
            ) { }

    public record Resposta(
            UUID publicId,
            String nome,
            String imagemUrl
    ) {
    }
}
