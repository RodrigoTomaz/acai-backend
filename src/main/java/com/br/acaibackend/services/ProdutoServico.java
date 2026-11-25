package com.br.acaibackend.services;

import com.br.acaibackend.dtos.ProdutoDtos;
import com.br.acaibackend.entities.Produto;
import com.br.acaibackend.mappers.TradutorBase;
import com.br.acaibackend.repositories.RepositorioBase;
import org.springframework.stereotype.Service;

@Service
public class ProdutoServico extends ServicoBase<Produto, ProdutoDtos.Requisicao, ProdutoDtos.Resposta> {
    public ProdutoServico(RepositorioBase<Produto, Long> repositorioBase, TradutorBase<Produto, ProdutoDtos.Requisicao, ProdutoDtos.Resposta> mapperBase) {
        super(repositorioBase, mapperBase);
    }
}
