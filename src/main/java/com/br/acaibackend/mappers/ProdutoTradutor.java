package com.br.acaibackend.mappers;

import com.br.acaibackend.dtos.ProdutoDtos;
import com.br.acaibackend.entities.Produto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.ArrayList;
import java.util.List;

@Mapper(
        componentModel = "spring",
        uses = {
                AcompanhamentoTradutor.class
        }
)
public interface ProdutoTradutor extends TradutorBase<Produto, ProdutoDtos.Requisicao, ProdutoDtos.Resposta> {
    @Override
    @Mapping(target = "categoria", ignore = true)
    @Mapping(target = "acompanhamentos", source = "acompanhamentos", ignore = true)
    Produto paraEntidade(ProdutoDtos.Requisicao requesicao);

    @Override
    @Mapping(target = "acompanhamentos", source = "acompanhamentos", qualifiedByName = "produto-acompanhamento-resposta")
    ProdutoDtos.Resposta paraResposta(Produto produto);

    @Override
    @Mapping(target = "categoria", ignore = true)
    @Mapping(target = "acompanhamentos", source = "acompanhamentos", ignore = true)
    Produto atualizarEntidade(
            ProdutoDtos.Requisicao requisicao,
            @MappingTarget Produto produto
    );

    default List<ProdutoDtos.ProdutoCatalogo> paraProdutosCatalogo(List<Produto> produtos) {
        List<ProdutoDtos.ProdutoCatalogo> produtoCatalogo = new ArrayList<>( produtos.size() );

        for (Produto produto : produtos) {
            produtoCatalogo.add( new ProdutoDtos.ProdutoCatalogo(produto.getPublicId(), produto.getNome(), produto.getSubtitulo(), produto.getPrecoBase(), produto.getImagemUrl()));
        }

        return produtoCatalogo;
    };
}
