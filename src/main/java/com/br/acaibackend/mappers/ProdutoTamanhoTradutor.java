package com.br.acaibackend.mappers;

import com.br.acaibackend.dtos.ProdutoTamanhoDtos;
import com.br.acaibackend.entities.ProdutoTamanho;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface ProdutoTamanhoTradutor extends TradutorBase<ProdutoTamanho, ProdutoTamanhoDtos.Requisicao, ProdutoTamanhoDtos.Resposta> {
    @Override
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "nome", source = "nome")
    @Mapping(target = "preco", source = "preco")
    @Mapping(target = "descricao", source = "descricao")
    ProdutoTamanho paraEntidade(ProdutoTamanhoDtos.Requisicao requisicao);

    @Override
    @Mapping(target = "produto", source = "produto.publicId")
    ProdutoTamanhoDtos.Resposta paraResposta(ProdutoTamanho produtoTamanho);

    ProdutoTamanhoDtos.TamanhoCatalogo paraTamanhoCatalogo(ProdutoTamanho produtoTamanho);

    @Override
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "nome", source = "nome")
    @Mapping(target = "preco", source = "preco")
    @Mapping(target = "descricao", source = "descricao")
    ProdutoTamanho atualizarEntidade(
            ProdutoTamanhoDtos.Requisicao requisicao,
            @MappingTarget ProdutoTamanho produtoTamanho
    );
}
