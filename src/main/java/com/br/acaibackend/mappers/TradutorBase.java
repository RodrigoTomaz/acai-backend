package com.br.acaibackend.mappers;

import org.mapstruct.MappingTarget;

import java.util.List;

public interface TradutorBase<Entidade, Requisicao, Resposta> {
    Entidade paraEntidade(Requisicao requesicao);

    Resposta paraResposta(Entidade entidade);

    Entidade atualizarEntidade(Requisicao requisicao, @MappingTarget Entidade entidade);

    List<Resposta> entidadeListaParaRespostaLista(List<Entidade> entidades);

    List<Entidade> requisicaoListaParaEntidadeList(List<Requisicao> requisicao);
}