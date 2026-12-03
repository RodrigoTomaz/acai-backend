package com.br.acaibackend.services;

import com.br.acaibackend.dtos.CategoriaDtos;
import com.br.acaibackend.entities.Categoria;
import com.br.acaibackend.mappers.TradutorBase;
import com.br.acaibackend.repositories.RepositorioBase;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class CategoriaServico extends ServicoBase<Categoria, CategoriaDtos.Requisicao, CategoriaDtos.Resposta> {
    public CategoriaServico(RepositorioBase<Categoria, Long> repositorioBase, TradutorBase<Categoria, CategoriaDtos.Requisicao, CategoriaDtos.Resposta> mapperBase) {
        super(repositorioBase, mapperBase);
    }

    @Override
    @Transactional
    @PreAuthorize("hasRole('ADMIN')")
    public CategoriaDtos.Resposta criar(CategoriaDtos.Requisicao requisicao) {
        return super.criar(requisicao);
    }

    @Override
    @Transactional
    @PreAuthorize("hasRole('ADMIN')")
    public CategoriaDtos.Resposta atualizar(UUID publicId, CategoriaDtos.Requisicao requisicao) {
        return super.atualizar(publicId, requisicao);
    }

    @Override
    @Transactional
    @PreAuthorize("hasRole('ADMIN')")
    public void deletar(UUID publicId) {
        super.deletar(publicId);
    }
}
