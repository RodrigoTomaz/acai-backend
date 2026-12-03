package com.br.acaibackend.services;

import com.br.acaibackend.dtos.EnderecoDtos;
import com.br.acaibackend.entities.Endereco;
import com.br.acaibackend.mappers.TradutorBase;
import com.br.acaibackend.repositories.EnderecoRepositorio;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class EnderecoServico extends ServicoBase<Endereco, EnderecoDtos.Requisicao, EnderecoDtos.Resposta> {
    private final EnderecoRepositorio enderecoRepositorio;

    public EnderecoServico(EnderecoRepositorio repositorioBase, TradutorBase<Endereco, EnderecoDtos.Requisicao, EnderecoDtos.Resposta> mapperBase) {
        super(repositorioBase, mapperBase);
        this.enderecoRepositorio = repositorioBase;
    }

    @Transactional(readOnly = true)
    public List<EnderecoDtos.Resposta> listarPorUsuario(UUID usuarioId) {
        return enderecoRepositorio.listarPorUsuario(usuarioId).stream().map(mapperBase::paraResposta).toList();
    }
}
