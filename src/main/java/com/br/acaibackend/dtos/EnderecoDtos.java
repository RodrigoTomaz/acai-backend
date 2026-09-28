package com.br.acaibackend.dtos;

import com.br.acaibackend.enums.TipoEnderecoEnum;

import java.util.UUID;

public class EnderecoDtos {
    public record Requisicao(
            TipoEnderecoEnum tipo,
            String cep,
            String logradouro,
            String bairro,
            String cidade,
            String estado,
            String referencia,
            String complemento,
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
