package com.br.acaibackend.mappers;

import com.br.acaibackend.dtos.ProdutoDtos;
import com.br.acaibackend.entities.Produto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(
        componentModel = "spring",
        uses = {
                AcompanhamentoTradutor.class,
                ProdutoTamanhoTradutor.class
        }
)
public interface ProdutoTradutor extends TradutorBase<Produto, ProdutoDtos.Requisicao, ProdutoDtos.Resposta> {
    @Override
    @Mapping(target = "categoria", ignore = true)
    @Mapping(target = "acompanhamentos", source = "acompanhamentos", ignore = true)
    @Mapping(target = "produtoTamanhos", ignore = true)
    Produto paraEntidade(ProdutoDtos.Requisicao requesicao);

    @Override
    @Mapping(target = "acompanhamentos", source = "acompanhamentos", qualifiedByName = "produto-acompanhamento-resposta")
    ProdutoDtos.Resposta paraResposta(Produto produto);

    @Override
    @Mapping(target = "categoria", ignore = true)
    @Mapping(target = "acompanhamentos", source = "acompanhamentos", ignore = true)
    @Mapping(target = "produtoTamanhos", ignore = true)
    Produto atualizarEntidade(
            ProdutoDtos.Requisicao requisicao,
            @MappingTarget Produto produto
    );

    @Mapping(target = "categoriaPublicId", source = "categoria.publicId")
    @Mapping(target = "categoriaNome", source = "categoria.nome")
    @Mapping(target = "tamanhos", source = "produtoTamanhos")
    ProdutoDtos.ProdutoCatalogo paraProdutoCatalogo(Produto produto);

    List<ProdutoDtos.ProdutoCatalogo> paraProdutosCatalogo(List<Produto> produtos);
}
