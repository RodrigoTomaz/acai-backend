package com.br.acaibackend.entities;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.List;

@Entity
@Table(name = "tb_acompanhamento")
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor(access = AccessLevel.PROTECTED)
@EqualsAndHashCode(of = "nome")
@Builder(builderMethodName = "create")
public class Acompanhamento extends EntidadeBase<Long> {
    private String nome;

    private BigDecimal preco;

    @ManyToMany(fetch = FetchType.LAZY, mappedBy = "acompanhamentos")
    private List<Produto> produtos;
}
