package com.br.acaibackend.controller;

import com.br.acaibackend.dtos.ProdutoDtos;
import com.br.acaibackend.entities.Produto;
import com.br.acaibackend.services.ProdutoServico;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("produtos")
public class ProdutoController extends ControllerBase<Produto, ProdutoDtos.Requisicao, ProdutoDtos.Resposta, ProdutoServico> {
    protected ProdutoController(ProdutoServico service) {
        super(service);
    }

    @GetMapping("catalogo")
    public ResponseEntity<List<ProdutoDtos.ProdutoCatalogo>> buscarProdutosCatalogo() {
        return ResponseEntity.ok(service.buscarProdutosCatalogo());
    }

    @GetMapping("catalogo/categoria/{categoriaPublicId}")
    public ResponseEntity<List<ProdutoDtos.ProdutoCatalogo>> buscarProdutoPorCategoria(
            @PathVariable UUID categoriaPublicId
    ) {
        return ResponseEntity.ok( service.buscarProdutoPorCategoria( categoriaPublicId ) );
    }
}
