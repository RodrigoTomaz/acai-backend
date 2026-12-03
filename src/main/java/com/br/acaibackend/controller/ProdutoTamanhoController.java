package com.br.acaibackend.controller;

import com.br.acaibackend.dtos.ProdutoTamanhoDtos;
import com.br.acaibackend.entities.ProdutoTamanho;
import com.br.acaibackend.services.ProdutoTamanhoServico;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("produto-tamanhos")
public class ProdutoTamanhoController extends ControllerBase<
        ProdutoTamanho,
        ProdutoTamanhoDtos.Requisicao,
        ProdutoTamanhoDtos.Resposta,
        ProdutoTamanhoServico
        > {
    protected ProdutoTamanhoController(ProdutoTamanhoServico service) {
        super(service);
    }
}
