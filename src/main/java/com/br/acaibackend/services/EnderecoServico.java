package com.br.acaibackend.services;

import com.br.acaibackend.dtos.EnderecoDtos;
import com.br.acaibackend.entities.Endereco;
import com.br.acaibackend.exceptions.EntidadeNaoEncontradaException;
import com.br.acaibackend.mappers.TradutorBase;
import com.br.acaibackend.repositories.EnderecoRepositorio;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class EnderecoServico extends ServicoBase<Endereco, EnderecoDtos.Requisicao, EnderecoDtos.Resposta> {
    private final EnderecoRepositorio enderecoRepositorio;

    public EnderecoServico(EnderecoRepositorio repositorioBase, TradutorBase<Endereco, EnderecoDtos.Requisicao, EnderecoDtos.Resposta> mapperBase) {
        super(repositorioBase, mapperBase);
        this.enderecoRepositorio = repositorioBase;
    }

    @Override
    @PreAuthorize("hasRole('ADMIN')")
    public List<EnderecoDtos.Resposta> listar() {
        return super.listar();
    }

    @Transactional(readOnly = true)
    @PreAuthorize("hasAnyRole('COSTUMER', 'ADMIN')")
    public List<EnderecoDtos.Resposta> listarPorUsuario(UUID usuarioId) {
        return enderecoRepositorio.listarPorUsuario(usuarioId).stream().map(mapperBase::paraResposta).toList();
    }

    @Transactional
    @PreAuthorize("hasAnyRole('COSTUMER', 'ADMIN')")
    public EnderecoDtos.Resposta criarParaUsuario(EnderecoDtos.Requisicao requisicao, UUID usuarioId) {
        Endereco endereco = mapperBase.paraEntidade(requisicao);
        endereco.setUsuarioId(usuarioId);
        endereco = enderecoRepositorio.save(endereco);
        return mapperBase.paraResposta(endereco);
    }

    @Transactional(readOnly = true)
    @PreAuthorize("hasAnyRole('COSTUMER', 'ADMIN')")
    public EnderecoDtos.Resposta buscarPorIdParaUsuario(UUID publicId, UUID usuarioId) {
        Endereco endereco = buscarEnderecoDoUsuario(publicId, usuarioId);
        return mapperBase.paraResposta(endereco);
    }

    @Transactional
    @PreAuthorize("hasAnyRole('COSTUMER', 'ADMIN')")
    public EnderecoDtos.Resposta atualizarParaUsuario(
            UUID publicId,
            EnderecoDtos.Requisicao requisicao,
            UUID usuarioId
    ) {
        Endereco endereco = buscarEnderecoDoUsuario(publicId, usuarioId);
        mapperBase.atualizarEntidade(requisicao, endereco);
        endereco = enderecoRepositorio.saveAndFlush(endereco);
        return mapperBase.paraResposta(endereco);
    }

    @Transactional
    @PreAuthorize("hasAnyRole('COSTUMER', 'ADMIN')")
    public void deletarParaUsuario(UUID publicId, UUID usuarioId) {
        Endereco endereco = buscarEnderecoDoUsuario(publicId, usuarioId);
        enderecoRepositorio.delete(endereco);
    }

    @PreAuthorize("hasAnyRole('COSTUMER', 'ADMIN')")
    private Endereco buscarEnderecoDoUsuario(UUID publicId, UUID usuarioId) {
        Endereco endereco = enderecoRepositorio.findByPublicId(publicId)
                .orElseThrow(() -> new EntidadeNaoEncontradaException(
                        "Registro não encontrado com o publicId: " + publicId
                ));

        boolean admin = SecurityContextHolder.getContext().getAuthentication().getAuthorities().stream()
                .anyMatch(authority -> authority.getAuthority().equals("ROLE_ADMIN"));
        if (!admin && !usuarioId.equals(endereco.getUsuarioId())) {
            throw new EntidadeNaoEncontradaException(
                    "Registro não encontrado com o publicId: " + publicId
            );
        }

        return endereco;
    }
}
