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
    @Column(unique = true, nullable = false)
    private String nome;

    private String subtitulo;

    private String descricao;

    private BigDecimal precoBase;

    private String imagemUrl;

    @ManyToOne(fetch = FetchType.LAZY)
    private Categoria categoria;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "tb_produto_acompanhamento",
            joinColumns = @JoinColumn(name = "produto_id"),
            inverseJoinColumns = @JoinColumn(name = "acompanhamento_id")
    )
    private List<Acompanhamento> acompanhamentos;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "produto", cascade = CascadeType.ALL)
    private List<ProdutoTamanho> produtoTamanhos;
}
