package com.br.acaibackend.services;

import com.br.acaibackend.entities.EntidadeBase;
import com.br.acaibackend.exceptions.EntidadeNaoEncontradaException;
import com.br.acaibackend.mappers.TradutorBase;
import com.br.acaibackend.repositories.RepositorioBase;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

public abstract class ServicoBase<Entidade extends EntidadeBase<Long>, Requisicao, Resposta> {

    protected final RepositorioBase<Entidade, Long> repositorioBase;
    protected final TradutorBase<Entidade, Requisicao, Resposta> mapperBase;

    public ServicoBase(RepositorioBase<Entidade, Long> repositorioBase, TradutorBase<Entidade, Requisicao, Resposta> mapperBase) {
        this.repositorioBase = repositorioBase;
        this.mapperBase = mapperBase;
    }

    @Transactional
    public Resposta criar(Requisicao requisicao) {
        Entidade entidade = mapperBase.paraEntidade(requisicao);
        entidade = repositorioBase.save(entidade);
        return mapperBase.paraResposta(entidade);
    }

    @Transactional(readOnly = true)
    public List<Resposta> listar() {
        return repositorioBase.findAll().stream()
                .map(mapperBase::paraResposta)
                .toList();
    }

    @Transactional(readOnly = true)
    public Resposta buscarPorPublicId(UUID publicId) {
        Entidade entidade = buscarEntidadePorPublicId(publicId);
        return mapperBase.paraResposta(entidade);
    }

    @Transactional
    public Resposta atualizar(UUID publicId, Requisicao requisicao) {
        Entidade entidade = buscarEntidadePorPublicId(publicId);
        mapperBase.atualizarEntidade(requisicao, entidade);
        entidade = repositorioBase.saveAndFlush(entidade);
        return mapperBase.paraResposta(entidade);
    }

    @Transactional
    public void deletar(UUID publicId) {
        Entidade entity = buscarEntidadePorPublicId(publicId);
        repositorioBase.delete(entity);
    }

    protected Entidade buscarEntidadePorPublicId(UUID publicId) {
        return repositorioBase.findByPublicId(publicId)
                .orElseThrow(() -> new EntidadeNaoEncontradaException("Registro não encontrado com o publicId: " + publicId));
    }
}