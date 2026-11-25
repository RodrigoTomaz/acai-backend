package com.br.acaibackend.entities;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "tb_produto_tamanho")
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor(access = AccessLevel.PROTECTED)
@Builder(builderMethodName = "create")
public class ProdutoTamanho extends EntidadeBase<Long> {
    private String nome;

    private BigDecimal preco;

    private String descricao;

    @ManyToOne(fetch = FetchType.LAZY)
    private Produto produto;
}
