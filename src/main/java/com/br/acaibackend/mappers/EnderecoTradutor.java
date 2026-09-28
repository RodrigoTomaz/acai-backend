package com.br.acaibackend.mappers;

import com.br.acaibackend.dtos.EnderecoDtos;
import com.br.acaibackend.entities.Endereco;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface EnderecoTradutor extends TradutorBase<Endereco, EnderecoDtos.Requisicao, EnderecoDtos.Resposta>{
}
