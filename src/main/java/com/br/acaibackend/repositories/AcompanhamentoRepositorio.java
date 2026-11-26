package com.br.acaibackend.repositories;

import com.br.acaibackend.entities.Acompanhamento;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.List;
import java.util.UUID;

@Repository
public interface AcompanhamentoRepositorio extends RepositorioBase<Acompanhamento, Long> {
    List<Acompanhamento> findAllByPublicIdIsIn(Collection<UUID> publicIds);
}