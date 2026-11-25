package com.br.acaibackend.controller;

import com.br.acaibackend.dtos.ProdutoDtos;
import com.br.acaibackend.entities.Produto;
import com.br.acaibackend.services.ProdutoServico;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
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

    @Override
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ProdutoDtos.Resposta> criar(ProdutoDtos.Requisicao requisicao) {
        return super.criar(requisicao);
    }

    @Override
    @PreAuthorize("hasAnyRole('CUSTUMER', 'ADMIN')")
    public ResponseEntity<List<ProdutoDtos.Resposta>> listar() {
        return super.listar();
    }

    @Override
    @PreAuthorize("hasAnyRole('CUSTUMER', 'ADMIN')")
    public ResponseEntity<ProdutoDtos.Resposta> buscarPorId(UUID publicId) {
        return super.buscarPorId(publicId);
    }

    @Override
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ProdutoDtos.Resposta> atualizar(UUID publicId, ProdutoDtos.Requisicao requisicao) {
        return super.atualizar(publicId, requisicao);
    }

    @Override
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deletar(UUID publicId) {
        return super.deletar(publicId);
    }
}
