package com.br.acaibackend.controller;

import com.br.acaibackend.dtos.EnderecoDtos;
import com.br.acaibackend.entities.Endereco;
import com.br.acaibackend.services.EnderecoServico;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;


@RestController
@RequestMapping("/enderecos")
public class EnderecoController extends ControllerBase<Endereco, EnderecoDtos.Requisicao, EnderecoDtos.Resposta, EnderecoServico>{
    protected EnderecoController(EnderecoServico service) {
        super(service);
    }

    @Override
    @PreAuthorize("hasAnyRole('COSTUMER', 'ADMIN')")
    public ResponseEntity<EnderecoDtos.Resposta> criar(EnderecoDtos.Requisicao requisicao) {
        return super.criar(requisicao);
    }

    @Override
    @PreAuthorize("hasAnyRole('ADMIN')")
    public ResponseEntity<List<EnderecoDtos.Resposta>> listar() {
        return super.listar();
    }

    @GetMapping("/usuario")
    @PreAuthorize("hasAnyRole('COSTUMER', 'ADMIN')")
    public ResponseEntity<List<EnderecoDtos.Resposta>> listarPorUsuario(@AuthenticationPrincipal Jwt jwt) {
        return ResponseEntity.ok(service.listarPorUsuario(UUID.fromString(jwt.getSubject())));
    }

    @Override
    @PreAuthorize("hasAnyRole('COSTUMER', 'ADMIN')")
    public ResponseEntity<EnderecoDtos.Resposta> buscarPorId(UUID publicId) {
        return super.buscarPorId(publicId);
    }

    @Override
    @PreAuthorize("hasAnyRole('COSTUMER', 'ADMIN')")
    public ResponseEntity<EnderecoDtos.Resposta> atualizar(UUID publicId, EnderecoDtos.Requisicao requisicao) {
        return super.atualizar(publicId, requisicao);
    }

    @Override
    @PreAuthorize("hasAnyRole('COSTUMER', 'ADMIN')")
    public ResponseEntity<Void> deletar(UUID publicId) {
        return super.deletar(publicId);
    }
}
