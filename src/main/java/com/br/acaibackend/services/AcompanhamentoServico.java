package com.br.acaibackend.services;

import com.br.acaibackend.dtos.AcompanhamentoDtos;
import com.br.acaibackend.entities.Acompanhamento;
import com.br.acaibackend.exceptions.EntidadeNaoEncontradaException;
import com.br.acaibackend.mappers.TradutorBase;
import com.br.acaibackend.repositories.AcompanhamentoRepositorio;
import com.br.acaibackend.repositories.RepositorioBase;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;
import java.util.UUID;

@Service
public class AcompanhamentoServico extends ServicoBase<Acompanhamento, AcompanhamentoDtos.Requisicao, AcompanhamentoDtos.Resposta> {
    private final AcompanhamentoRepositorio acompanhamentoRepositorio;

    public AcompanhamentoServico(RepositorioBase<Acompanhamento, Long> repositorioBase, TradutorBase<Acompanhamento, AcompanhamentoDtos.Requisicao, AcompanhamentoDtos.Resposta> mapperBase, AcompanhamentoRepositorio acompanhamentoRepositorio) {
        super(repositorioBase, mapperBase);
        this.acompanhamentoRepositorio = acompanhamentoRepositorio;
    }

    public List<Acompanhamento> buscarTodosPeloPublicId(Set<UUID> publicIds) {
        List<Acompanhamento> acompanhamentos = acompanhamentoRepositorio.findAllByPublicIdIsIn(publicIds);

        if (publicIds.size() != acompanhamentos.size()) {
            throw new EntidadeNaoEncontradaException("Um ou mais acompanhamentos não foram encontrados.");
        }

        return acompanhamentos;
    }
}
