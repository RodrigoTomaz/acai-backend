package com.br.acaibackend.controller;

import com.br.acaibackend.dtos.EnderecoDtos;
import com.br.acaibackend.services.EnderecoServico;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;


@RestController
@RequestMapping("/enderecos")
public class EnderecoController {
    private final EnderecoServico service;

    protected EnderecoController(EnderecoServico service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<EnderecoDtos.Resposta> criar(
            @RequestBody @Valid EnderecoDtos.Requisicao requisicao,
            @AuthenticationPrincipal Jwt jwt
    ) {
        EnderecoDtos.Resposta resposta = service.criarParaUsuario(requisicao, usuarioId(jwt));
        return ResponseEntity.status(HttpStatus.CREATED).body(resposta);
    }

    @GetMapping
    public ResponseEntity<List<EnderecoDtos.Resposta>> listar() {
        return ResponseEntity.ok(service.listar());
    }

    @GetMapping("/usuario")
    public ResponseEntity<List<EnderecoDtos.Resposta>> listarPorUsuario(@AuthenticationPrincipal Jwt jwt) {
        return ResponseEntity.ok(service.listarPorUsuario(usuarioId(jwt)));
    }

    @GetMapping("/{publicId}")
    public ResponseEntity<EnderecoDtos.Resposta> buscarPorId(
            @PathVariable UUID publicId,
            @AuthenticationPrincipal Jwt jwt
    ) {
        EnderecoDtos.Resposta resposta = service.buscarPorIdParaUsuario(
                publicId,
                usuarioId(jwt)
        );
        return ResponseEntity.ok(resposta);
    }

    @PutMapping("/{publicId}")
    public ResponseEntity<EnderecoDtos.Resposta> atualizar(
            @PathVariable UUID publicId,
            @RequestBody @Valid EnderecoDtos.Requisicao requisicao,
            @AuthenticationPrincipal Jwt jwt
    ) {
        EnderecoDtos.Resposta resposta = service.atualizarParaUsuario(
                publicId,
                requisicao,
                usuarioId(jwt)
        );
        return ResponseEntity.ok(resposta);
    }

    @DeleteMapping("/{publicId}")
    public ResponseEntity<Void> deletar(
            @PathVariable UUID publicId,
            @AuthenticationPrincipal Jwt jwt
    ) {
        service.deletarParaUsuario(publicId, usuarioId(jwt));
        return ResponseEntity.noContent().build();
    }

    private UUID usuarioId(Jwt jwt) {
        return UUID.fromString(jwt.getSubject());
    }
}
