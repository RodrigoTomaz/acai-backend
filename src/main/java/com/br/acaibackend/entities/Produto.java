package com.br.acaibackend.entities;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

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
    @Builder.Default
    private Set<Acompanhamento> acompanhamentos =  new HashSet<>();

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "produto", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<ProdutoTamanho> produtoTamanhos = new ArrayList<>();
}
