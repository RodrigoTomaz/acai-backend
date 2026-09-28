package com.br.acaibackend.enums;

public enum TipoEnderecoEnum {
    CASA(1L, "Casa"),
    TRABALHO(2L, "Trabalho"),
    OUTROS(3L, "Outro");

    private Long codigo;
    private String descricao;

    TipoEnderecoEnum(Long codigo, String descricao) {
        this.codigo = codigo;
        this.descricao = descricao;
    }

    public Long getCodigo() {
        return codigo;
    }
    public void setCodigo(Long codigo) {
        this.codigo = codigo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
}
