package com.br.acaibackend.entities;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.List;

@Entity
@Table(name = "TB_PRODUTO")
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor(access = AccessLevel.PROTECTED)
@Builder(builderMethodName = "create")
public class Produto extends EntidadeBase<Long> {
    private String nome;

    private String descricao;

    private BigDecimal precoBase;

    private String imagemUrl;

    @ManyToOne(fetch = FetchType.LAZY)
    private Categoria categoria;

    @ManyToMany(fetch = FetchType.LAZY)
    private List<ProdutoAcompanhamento> produtoAcompanhamentos;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "produto", cascade = CascadeType.ALL)
    private List<ProdutoTamanho> produtoTamanhos;
}
