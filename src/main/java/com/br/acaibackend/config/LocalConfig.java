package com.br.acaibackend.config;

import com.br.acaibackend.entities.Acompanhamento;
import com.br.acaibackend.entities.Categoria;
import com.br.acaibackend.entities.Produto;
import com.br.acaibackend.entities.ProdutoTamanho;
import com.br.acaibackend.repositories.AcompanhamentoRepositorio;
import com.br.acaibackend.repositories.CategoriaRepositorio;
import com.br.acaibackend.repositories.ProdutoRepositorio;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Profile("local")
@Configuration
@RequiredArgsConstructor
public class LocalConfig implements CommandLineRunner {

    private final CategoriaRepositorio categoriaRepositorio;

    private final AcompanhamentoRepositorio produtoAcompanhamentoRepositorio;

    private final ProdutoRepositorio produtoRepositorio;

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

        List<Acompanhamento> acompanhamentos = List.of(
                Acompanhamento.create()
                        .nome("Leite Condençado")
                        .preco(BigDecimal.valueOf(5))
                        .build(),

                Acompanhamento.create()
                        .nome("Nutella")
                        .preco(BigDecimal.valueOf(6.5))
                        .build()
        );

        produtoAcompanhamentoRepositorio.saveAll(acompanhamentos);

        Categoria categoria = categoriaRepositorio.findAll().stream().findFirst().get();

        List<Acompanhamento> produtoAcompanhamentos = produtoAcompanhamentoRepositorio.findAll().subList(0, 1);

        Produto produto = Produto.create()
                .nome("Creme de Açai")
                .subtitulo("Batido na hora, cremoso e super refrescante")
                .descricao("Nosso clássico açai do Pará 100% puro, batido com xarope de guaraná suave ou sem açucar.")
                .precoBase(BigDecimal.valueOf(10))
                .imagemUrl("https://images.pexels.com/photos/11094181/pexels-photo-11094181.jpeg")
                .categoria(categoria)
                .acompanhamentos(produtoAcompanhamentos.stream().collect(Collectors.toSet()))
                .build();

        produto.setProdutoTamanhos(List.of(
                ProdutoTamanho.create()
                        .nome("Pequeno 300ml")
                        .preco(BigDecimal.valueOf(10))
                        .descricao("Tamanho pequeno")
                        .produto(produto)
                        .build(),
                ProdutoTamanho.create()
                        .nome("Médio 500ml")
                        .preco(BigDecimal.valueOf(16))
                        .descricao("Tamanho médio")
                        .produto(produto)
                        .build()
        ));

        produtoRepositorio.save(produto);
    }
}