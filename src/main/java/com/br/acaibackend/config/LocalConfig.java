package com.br.acaibackend.config;

import com.br.acaibackend.entities.Categoria;
import com.br.acaibackend.repositories.CategoriaRepositorio;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import java.util.List;

@Profile("local")
@Configuration
@RequiredArgsConstructor
public class LocalConfig implements CommandLineRunner {

    private final CategoriaRepositorio categoriaRepositorio;

    @Override
    public void run(String... args) throws Exception {

        List<Categoria> categorias = List.of(
                Categoria.create()
                        .nome("Açaí")
                        .imagemUrl("https://images.unsplash.com/photo-1590301157890-4810ed352733?q=80&w=300&auto=format&fit=crop")
                        .build(),

                Categoria.create()
                        .nome("Pão de Queijo")
                        .imagemUrl("https://images.unsplash.com/photo-1598142982901-df6cec10ae35?q=80&w=870&auto=format&fit=crop&ixlib=rb-4.1.0&ixid=NHwxMjA3fDA%3D")
                        .build(),

                Categoria.create()
                        .nome("Combos")
                        .imagemUrl("https://images.unsplash.com/photo-1504674900247-0877df9cc836?q=80&w=300&auto=format&fit=crop")
                        .build(),

                Categoria.create()
                        .nome("Bebidas")
                        .imagemUrl("https://images.unsplash.com/photo-1514432324607-a09d9b4aefdd?q=80&w=300&auto=format&fit=crop")
                        .build()
        );

        categoriaRepositorio.saveAll(categorias);
    }
}