package com.br.acaibackend.repositories;

import com.br.acaibackend.entities.Endereco;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface EnderecoRepositorio extends RepositorioBase<Endereco, Long>{
    @Query(
            """
                SELECT endereco FROM Endereco endereco WHERE endereco.usuarioId = :usuarioId
            """
    )
     List<Endereco> listarPorUsuario(@Param("usuarioId") UUID usuarioId);
}
