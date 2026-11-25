package com.br.acaibackend.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import lombok.*;

import java.math.BigDecimal;
import java.util.List;

@Entity
@Table(name = "tb_produto_acompanhamento")
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor(access = AccessLevel.PROTECTED)
@Builder(builderMethodName = "create")
public class ProdutoAcompanhamento extends EntidadeBase<Long> {
    private String name;

    private BigDecimal price;

    @ManyToMany(fetch = FetchType.LAZY)
    private List<Produto> produtos;
}
