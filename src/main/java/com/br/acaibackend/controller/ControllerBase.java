package com.br.acaibackend.controller;

import com.br.acaibackend.entities.EntidadeBase;
import com.br.acaibackend.services.ServicoBase;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

public abstract class ControllerBase<Entidade extends EntidadeBase<Long>, Requisicao, Resposta, Servico extends ServicoBase<Entidade, Requisicao, Resposta>> {

    protected final Servico service;

    protected ControllerBase(Servico service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Resposta> criar(@RequestBody @Valid Requisicao requisicao) {
        Resposta resposta = service.criar(requisicao);
        return ResponseEntity.status(HttpStatus.CREATED).body(resposta);
    }

    @GetMapping
    public ResponseEntity<List<Resposta>> listar() {
        return ResponseEntity.ok(service.listar());
    }

    @GetMapping("/{publicId}")
    public ResponseEntity<Resposta> buscarPorId(@PathVariable UUID publicId) {
        return ResponseEntity.ok(service.buscarPorPublicId(publicId));
    }

    @PutMapping("/{publicId}")
    public ResponseEntity<Resposta> atualizar(
            @PathVariable UUID publicId,
            @RequestBody @Valid Requisicao requisicao) {
        return ResponseEntity.ok(service.atualizar(publicId, requisicao));
    }

    @DeleteMapping("/{publicId}")
    public ResponseEntity<Void> deletar(@PathVariable UUID publicId) {
        service.deletar(publicId);
        return ResponseEntity.noContent().build();
    }
}