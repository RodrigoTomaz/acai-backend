package com.br.acaibackend.repositories;

import com.br.acaibackend.entities.Produto;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProdutoRepositorio extends RepositorioBase<Produto, Long> {
    @Query("""
        SELECT p FROM Produto p
    """)
    List<Produto> buscarProdutosCatalogo();
}
