package com.br.acaibackend.services;

import com.br.acaibackend.dtos.AcompanhamentoDtos;
import com.br.acaibackend.entities.Acompanhamento;
import com.br.acaibackend.exceptions.EntidadeNaoEncontradaException;
import com.br.acaibackend.mappers.TradutorBase;
import com.br.acaibackend.repositories.AcompanhamentoRepositorio;
import com.br.acaibackend.repositories.RepositorioBase;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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

    @Override
    @PreAuthorize("hasRole('ADMIN')")
    public AcompanhamentoDtos.Resposta atualizar(UUID publicId, AcompanhamentoDtos.Requisicao requisicao) {
        return super.atualizar(publicId, requisicao);
    }

    @Override
    @PreAuthorize("hasRole('ADMIN')")
    public AcompanhamentoDtos.Resposta criar(AcompanhamentoDtos.Requisicao requisicao) {
        return super.criar(requisicao);
    }

    @Override
    @PreAuthorize("hasRole('ADMIN')")
    public List<AcompanhamentoDtos.Resposta> listar() {
        return super.listar();
    }

    @Override
    @PreAuthorize("hasRole('ADMIN')")
    public AcompanhamentoDtos.Resposta buscarPorPublicId(UUID publicId) {
        return super.buscarPorPublicId(publicId);
    }

    @Override
    @PreAuthorize("hasRole('ADMIN')")
    public void deletar(UUID publicId) {
        super.deletar(publicId);
    }

    @Override
    @PreAuthorize("hasRole('ADMIN')")
    protected Acompanhamento buscarEntidadePorPublicId(UUID publicId) {
        return super.buscarEntidadePorPublicId(publicId);
    }

    @Transactional(readOnly = true)
    @PreAuthorize("hasAnyRole('COSTUMER', 'ADMIN')")
    public List<Acompanhamento> buscarTodosPeloPublicId(Set<UUID> publicIds) {
        List<Acompanhamento> acompanhamentos = acompanhamentoRepositorio.findAllByPublicIdIsIn(publicIds);

        if (publicIds.size() != acompanhamentos.size()) {
            throw new EntidadeNaoEncontradaException("Um ou mais acompanhamentos não foram encontrados.");
        }

        return acompanhamentos;
    }
}
