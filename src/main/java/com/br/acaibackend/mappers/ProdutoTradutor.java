package com.br.acaibackend.mappers;

import com.br.acaibackend.dtos.ProdutoDtos;
import com.br.acaibackend.entities.Produto;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProdutoTradutor extends TradutorBase<Produto, ProdutoDtos.Requisicao, ProdutoDtos.Resposta> { }
