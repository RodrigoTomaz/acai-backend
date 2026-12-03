package com.br.acaibackend.services;

import com.br.acaibackend.dtos.ProdutoDtos;
import com.br.acaibackend.entities.Acompanhamento;
import com.br.acaibackend.entities.Categoria;
import com.br.acaibackend.entities.Produto;
import com.br.acaibackend.mappers.ProdutoTradutor;
import com.br.acaibackend.mappers.TradutorBase;
import com.br.acaibackend.repositories.ProdutoRepositorio;
import com.br.acaibackend.repositories.RepositorioBase;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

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
    @Transactional
    @PreAuthorize("hasRole('ADMIN')")
    public ProdutoDtos.Resposta criar(ProdutoDtos.Requisicao requisicao) {
        Produto produto = produtoTradutor.paraEntidade(requisicao);

        Categoria categoria = categoriaServico.buscarEntidadePorPublicId(requisicao.categoria());

        List<Acompanhamento> acompanhamentos = acompanhamentoServico.buscarTodosPeloPublicId(requisicao.acompanhamentos());

        produto.setAcompanhamentos(acompanhamentos.stream().collect(Collectors.toSet()));

        produto.setCategoria(categoria);

        produto = produtoRepositorio.save(produto);

        return produtoTradutor.paraResposta(produto);
    }

    @Override
    @Transactional(readOnly = true)
    @PreAuthorize("hasAnyRole('COSTUMER', 'ADMIN')")
    public List<ProdutoDtos.Resposta> listar() {
        return super.listar();
    }

    @Override
    @Transactional(readOnly = true)
    @PreAuthorize("hasAnyRole('COSTUMER', 'ADMIN')")
    public ProdutoDtos.Resposta buscarPorPublicId(UUID publicId) {
        return super.buscarPorPublicId(publicId);
    }

    @Override
    @Transactional
    @PreAuthorize("hasRole('ADMIN')")
    public ProdutoDtos.Resposta atualizar(UUID publicId, ProdutoDtos.Requisicao requisicao) {
        Produto produto = this.buscarEntidadePorPublicId(publicId);

        Categoria categoria = categoriaServico.buscarEntidadePorPublicId(requisicao.categoria());

        List<Acompanhamento> acompanhamentos = acompanhamentoServico.buscarTodosPeloPublicId(requisicao.acompanhamentos());

        mapperBase.atualizarEntidade(requisicao, produto);

        produto.setCategoria(categoria);

        produto.getAcompanhamentos().clear();

        produto.getAcompanhamentos().addAll(acompanhamentos);

        produto = repositorioBase.saveAndFlush(produto);

        return mapperBase.paraResposta( produto );
    }

    @Override
    @Transactional
    @PreAuthorize("hasRole('ADMIN')")
    public void deletar(UUID publicId) {
        super.deletar(publicId);
    }

    @Transactional(readOnly = true)
    public List<ProdutoDtos.ProdutoCatalogo> buscarProdutosCatalogo() {
        return produtoTradutor.paraProdutosCatalogo( produtoRepositorio.buscarProdutosCatalogo() );
    }

    @Transactional(readOnly = true)
    public List<ProdutoDtos.ProdutoCatalogo> buscarProdutoPorCategoria(UUID categoriaPublicId) {
        List<Produto> produtos = produtoRepositorio.buscarProdutosCatalogoPorCategoria(categoriaPublicId);

        return produtoTradutor.paraProdutosCatalogo( produtos );
    }
}
