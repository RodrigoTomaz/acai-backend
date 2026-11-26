package com.br.acaibackend.mappers;

import com.br.acaibackend.dtos.AcompanhamentoDtos;
import com.br.acaibackend.entities.Acompanhamento;
import org.mapstruct.Mapper;
import org.mapstruct.Named;

import java.util.List;

@Mapper(componentModel = "spring")
public interface AcompanhamentoTradutor extends TradutorBase<Acompanhamento, AcompanhamentoDtos.Requisicao, AcompanhamentoDtos.Resposta> {
    @Named("produto-acompanhamento-resposta")
    default List<AcompanhamentoDtos.Resposta> entidadeListaParaRespostaLista(List<Acompanhamento> acompanhamentos) {
        return acompanhamentos.stream().map(this::paraResposta).toList();
    }
}
