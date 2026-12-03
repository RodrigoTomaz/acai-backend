package com.br.acaibackend.dtos;

import com.br.acaibackend.enums.TipoEnderecoEnum;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.util.UUID;

public class EnderecoDtos {
    public record Requisicao(
            @NotNull
            TipoEnderecoEnum tipo,
            @NotBlank
            String cep,
            @NotBlank
            String logradouro,
            @NotBlank
            String bairro,
            @NotBlank
            String cidade,
            @NotBlank
            String estado,
            String referencia,
            String complemento,
            @Positive
            Long numero) {
    }

    public record Resposta(
            UUID publicId,
            TipoEnderecoEnum tipo,
            String cep,
            String logradouro,
            String bairro,
            String cidade,
            String estado,
            String referencia,
            String complemento,
            Long numero
    ) {
    }
}
