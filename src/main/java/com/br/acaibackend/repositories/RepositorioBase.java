package com.br.acaibackend.repositories;

import com.br.acaibackend.entities.EntidadeBase;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.NoRepositoryBean;

import java.util.Optional;
import java.util.UUID;

@NoRepositoryBean
public interface RepositorioBase<E extends EntidadeBase<Long>, ID> extends JpaRepository<E, ID> {
    Optional<E> findByPublicId(UUID publicId);
}