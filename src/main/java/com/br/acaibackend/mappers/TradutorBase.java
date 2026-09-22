package com.br.acaibackend.mappers;

import org.mapstruct.MappingTarget;

public interface TradutorBase<Entidade, Requisicao, Resposta> {
    Entidade paraEntidade(Requisicao requesicao);

    Resposta paraResposta(Entidade entidade);

    Entidade atualizarEntidade(Requisicao requisicao, @MappingTarget Entidade entidade);
}