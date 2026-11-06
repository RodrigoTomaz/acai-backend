package com.br.acaibackend.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "tb_categoria")
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor(access = AccessLevel.PROTECTED)
@Builder(builderMethodName = "create")
public class Categoria extends EntidadeBase<Long> {
    @Column(nullable = false, unique = true)
    private String nome;

    @Column(nullable = false)
    private String imagemUrl;
}
