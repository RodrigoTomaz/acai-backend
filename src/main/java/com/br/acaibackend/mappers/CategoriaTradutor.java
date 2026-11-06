package com.br.acaibackend.mappers;

import com.br.acaibackend.dtos.CategoriaDtos;
import com.br.acaibackend.entities.Categoria;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CategoriaTradutor extends TradutorBase<Categoria, CategoriaDtos.Requisicao, CategoriaDtos.Resposta> { }
