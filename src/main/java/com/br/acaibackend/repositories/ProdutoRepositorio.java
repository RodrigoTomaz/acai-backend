package com.br.acaibackend.repositories;

import com.br.acaibackend.entities.Produto;
import org.springframework.stereotype.Repository;

@Repository
public interface ProdutoRepositorio extends RepositorioBase<Produto, Long> { }
