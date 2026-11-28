package com.br.acaibackend.services;

import com.br.acaibackend.dtos.ProdutoDtos;
import com.br.acaibackend.entities.Acompanhamento;
import com.br.acaibackend.entities.Categoria;
import com.br.acaibackend.entities.Produto;
import com.br.acaibackend.exceptions.EntidadeNaoEncontradaException;
import com.br.acaibackend.mappers.ProdutoTradutor;
import com.br.acaibackend.mappers.TradutorBase;
import com.br.acaibackend.repositories.ProdutoRepositorio;
import com.br.acaibackend.repositories.RepositorioBase;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class ProdutoServico extends ServicoBase<Produto, ProdutoDtos.Requisicao, ProdutoDtos.Resposta> {

    private final ProdutoRepositorio produtoRepositorio;

    private final ProdutoTradutor produtoTradutor;

    private final CategoriaServico categoriaServico;

    private final AcompanhamentoServico acompanhamentoServico;

    public ProdutoServico(RepositorioBase<Produto, Long> repositorioBase, TradutorBase<Produto, ProdutoDtos.Requisicao, ProdutoDtos.Resposta> mapperBase, ProdutoRepositorio produtoRepositorio, ProdutoTradutor produtoTradutor, CategoriaServico categoriaServico, AcompanhamentoServico acompanhamentoServico) {
        super(repositorioBase, mapperBase);
        this.produtoRepositorio = produtoRepositorio;
        this.produtoTradutor = produtoTradutor;
        this.categoriaServico = categoriaServico;
        this.acompanhamentoServico = acompanhamentoServico;
    }

    @Override
    @PreAuthorize("hasRole('ADMIN')")
    @Transactional
    public ProdutoDtos.Resposta criar(ProdutoDtos.Requisicao requisicao) {
        Produto produto = produtoTradutor.paraEntidade(requisicao);

        Categoria categoria = categoriaServico.buscarEntidadePorPublicId(requisicao.categoria());

        List<Acompanhamento> acompanhamentos = acompanhamentoServico.buscarTodosPeloPublicId(requisicao.acompanhamentos());

        produto.setAcompanhamentos(acompanhamentos);

        produto.setCategoria(categoria);

        produto = produtoRepositorio.save(produto);

        return produtoTradutor.paraResposta(produto);
    }

    @Override
    @PreAuthorize("hasAnyRole('CUSTUMER', 'ADMIN')")
    public List<ProdutoDtos.Resposta> listar() {
        return super.listar();
    }

    @Override
    @PreAuthorize("hasAnyRole('CUSTUMER', 'ADMIN')")
    public ProdutoDtos.Resposta buscarPorPublicId(UUID publicId) {
        return super.buscarPorPublicId(publicId);
    }

    @Override
    @PreAuthorize("hasRole('ADMIN')")
    public ProdutoDtos.Resposta atualizar(UUID publicId, ProdutoDtos.Requisicao requisicao) {
        return super.atualizar(publicId, requisicao);
    }

    @Override
    @PreAuthorize("hasRole('ADMIN')")
    public void deletar(UUID publicId) {
        super.deletar(publicId);
    }

    public List<ProdutoDtos.ProdutoCatalogo> buscarProdutosCatalogo() {
        return produtoTradutor.paraProdutosCatalogo(produtoRepositorio.buscarProdutosCatalogo());
    }
}
