package com.br.acaibackend.controller;

import com.br.acaibackend.dtos.AcompanhamentoDtos;
import com.br.acaibackend.entities.Acompanhamento;
import com.br.acaibackend.services.AcompanhamentoServico;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("acompanhamentos")
public class AcompanhamentoController extends ControllerBase<Acompanhamento, AcompanhamentoDtos.Requisicao, AcompanhamentoDtos.Resposta, AcompanhamentoServico> {
    protected AcompanhamentoController(AcompanhamentoServico service) {
        super(service);
    }
}
