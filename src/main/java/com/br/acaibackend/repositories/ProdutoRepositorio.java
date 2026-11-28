package com.br.acaibackend.repositories;

import com.br.acaibackend.entities.Produto;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface ProdutoRepositorio extends RepositorioBase<Produto, Long> {
    @Query("""
        SELECT p FROM Produto p
    """)
    List<Produto> buscarProdutosCatalogo();

    @Query("""
        SELECT p FROM Produto p 
            WHERE p.categoria.publicId = :categoriaPublicId
    """)
    List<Produto> buscarProdutosCatalogoPorCategoria(@Param("categoriaPublicId") UUID categoriaPublicId);
}
