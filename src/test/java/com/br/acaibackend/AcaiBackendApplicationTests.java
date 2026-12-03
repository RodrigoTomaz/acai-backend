package com.br.acaibackend;

import com.br.acaibackend.dtos.ProdutoDtos;
import com.br.acaibackend.services.ProdutoServico;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class AcaiBackendApplicationTests {

    @Autowired
    private ProdutoServico produtoServico;

    @Test
    void contextLoads() {
    }

    @Test
    void catalogoRetornaTamanhosEAcompanhamentosDoProduto() {
        ProdutoDtos.ProdutoCatalogo produto = produtoServico.buscarProdutosCatalogo()
                .stream()
                .findFirst()
                .orElseThrow();

        Assertions.assertEquals("Açaí", produto.categoriaNome());
        Assertions.assertFalse(produto.tamanhos().isEmpty());
        Assertions.assertFalse(produto.acompanhamentos().isEmpty());
        Assertions.assertNotNull(produto.tamanhos().get(0).publicId());
        Assertions.assertNotNull(produto.acompanhamentos().get(0).publicId());
    }
}
