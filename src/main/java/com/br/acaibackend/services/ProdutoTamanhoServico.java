package com.br.acaibackend.services;

import com.br.acaibackend.dtos.ProdutoTamanhoDtos;
import com.br.acaibackend.entities.Produto;
import com.br.acaibackend.entities.ProdutoTamanho;
import com.br.acaibackend.exceptions.EntidadeNaoEncontradaException;
import com.br.acaibackend.mappers.ProdutoTamanhoTradutor;
import com.br.acaibackend.repositories.ProdutoRepositorio;
import com.br.acaibackend.repositories.ProdutoTamanhoRepositorio;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class ProdutoTamanhoServico extends ServicoBase<ProdutoTamanho, ProdutoTamanhoDtos.Requisicao, ProdutoTamanhoDtos.Resposta> {
    private final ProdutoServico produtoServico;
    private final ProdutoTamanhoRepositorio produtoTamanhoRepositorio;
    private final ProdutoTamanhoTradutor produtoTamanhoTradutor;

    public ProdutoTamanhoServico(
            ProdutoServico produtoServico, ProdutoTamanhoRepositorio produtoTamanhoRepositorio,
            ProdutoTamanhoTradutor produtoTamanhoTradutor
    ) {
        super(produtoTamanhoRepositorio, produtoTamanhoTradutor);
        this.produtoServico = produtoServico;
        this.produtoTamanhoRepositorio = produtoTamanhoRepositorio;
        this.produtoTamanhoTradutor = produtoTamanhoTradutor;
    }

    @Override
    @Transactional
    @PreAuthorize("hasRole('ADMIN')")
    public ProdutoTamanhoDtos.Resposta criar(ProdutoTamanhoDtos.Requisicao requisicao) {
        ProdutoTamanho produtoTamanho = produtoTamanhoTradutor.paraEntidade(requisicao);
        produtoTamanho.setProduto(produtoServico.buscarEntidadePorPublicId(requisicao.produto()));
        produtoTamanho = produtoTamanhoRepositorio.save(produtoTamanho);
        return produtoTamanhoTradutor.paraResposta(produtoTamanho);
    }

    @Override
    @Transactional(readOnly = true)
    @PreAuthorize("hasRole('ADMIN')")
    public List<ProdutoTamanhoDtos.Resposta> listar() {
        return super.listar();
    }

    @Override
    @Transactional(readOnly = true)
    @PreAuthorize("hasRole('ADMIN')")
    public ProdutoTamanhoDtos.Resposta buscarPorPublicId(UUID publicId) {
        return super.buscarPorPublicId(publicId);
    }

    @Override
    @Transactional
    @PreAuthorize("hasRole('ADMIN')")
    public ProdutoTamanhoDtos.Resposta atualizar(UUID publicId, ProdutoTamanhoDtos.Requisicao requisicao) {
        ProdutoTamanho produtoTamanho = buscarEntidadePorPublicId(publicId);
        produtoTamanhoTradutor.atualizarEntidade(requisicao, produtoTamanho);
        produtoTamanho.setProduto(produtoServico.buscarEntidadePorPublicId(requisicao.produto()));
        produtoTamanho = produtoTamanhoRepositorio.saveAndFlush(produtoTamanho);
        return produtoTamanhoTradutor.paraResposta(produtoTamanho);
    }

    @Override
    @Transactional
    @PreAuthorize("hasRole('ADMIN')")
    public void deletar(UUID publicId) {
        super.deletar(publicId);
    }
}
