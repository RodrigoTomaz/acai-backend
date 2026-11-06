package com.br.acaibackend.controller;

import com.br.acaibackend.dtos.CategoriaDtos;
import com.br.acaibackend.entities.Categoria;
import com.br.acaibackend.services.CategoriaServico;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/categorias")
public class CategoriaController extends ControllerBase<Categoria,  CategoriaDtos.Requisicao, CategoriaDtos.Resposta, CategoriaServico>{
    protected CategoriaController(CategoriaServico service) {
        super(service);
    }
}
