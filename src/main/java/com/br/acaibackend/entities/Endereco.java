package com.br.acaibackend.entities;

import com.br.acaibackend.enums.TipoEnderecoEnum;
import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity
@Table(name = "tb_endereco")
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor(access = AccessLevel.PROTECTED)
@Builder(builderMethodName = "create")
public class Endereco extends EntidadeBase<Long>{
    @Column
    private TipoEnderecoEnum tipo;

    @Column
    private String cep;

    @Column
    private String logradouro;

    @Column
    private String bairro;

    @Column
    private String cidade;

    @Column
    private String estado;

    @Column
    private String referencia;

    @Column
    private String complemento;

    @Column
    private Long numero;

    @Column
    private UUID usuarioId;
}