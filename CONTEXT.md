# Contexto do backend

Este documento descreve a arquitetura e os contratos observados no backend `acai-backend`. Use-o como guia obrigatório antes de planejar ou implementar alterações, mas confira sempre o código atual: o código e os testes são a fonte de verdade quando este documento ficar desatualizado.

## 1. Objetivo e tecnologias

API REST de um sistema de lanchonete/delivery, implementada com:

- Java 17.
- Spring Boot 4.
- Spring MVC, Spring Security, OAuth2 Resource Server e JWT.
- Spring Data JPA / Hibernate.
- Jakarta Bean Validation.
- MapStruct para conversão entre entidades e DTOs.
- Maven.
- H2 no perfil `local`; Oracle configurado no perfil `desenvolvimento`.

O mobile está em outro repositório (`acai`). Não presuma que uma mudança neste backend também altera ou valida os contratos do mobile. Confira o contrato nos dois lados quando a tarefa envolver integração.

## 2. Regra principal para agentes

Antes de qualquer alteração:

1. Leia este arquivo e as instruções de `AGENTS.md`.
2. Examine as classes existentes da funcionalidade e as camadas relacionadas; procure primeiro um padrão já usado.
3. Confirme no código os endpoints, DTOs, papéis, relacionamentos e tipos. Não invente rotas, campos, estados, permissões ou comportamento.
4. Se a solicitação depender de comportamento que ainda não existe, esclareça a lacuna ou implemente o fluxo completo; não descreva a proposta como funcionalidade já disponível.
5. Atualize este documento somente quando uma decisão arquitetural ou convenção realmente mudar.

Evite alterações laterais e abstrações prematuras. Preserve as convenções do projeto, valide entradas, mantenha regras de negócio em serviços e não exponha entidades JPA diretamente pela API.

## 3. Estrutura e responsabilidades

Código Java em `src/main/java/com/br/acaibackend`, agrupado por responsabilidade:

| Pacote | Responsabilidade |
|---|---|
| `config` | Configuração Spring, segurança, CORS e dados exclusivamente locais. |
| `controller` | Rotas HTTP, parâmetros, validação de payload e códigos de resposta. |
| `dtos` | Contratos de entrada e saída da API. |
| `entities` | Modelo persistido JPA. |
| `enums` | Vocabulários fechados usados no domínio/API. |
| `exceptions` | Exceções de domínio/aplicação. |
| `mappers` | Conversão entre DTOs e entidades via MapStruct. |
| `repositories` | Acesso a dados com Spring Data JPA. |
| `services` | Regras de negócio, transações e orquestração dos repositórios. |

O fluxo normal é:

`HTTP → Controller → Service → Repository → Entity`

Para respostas e requisições:

`DTO ↔ Mapper/Tradutor ↔ Entity`

Não crie uma camada extra de repository/DAO, facade ou mapper manual sem uma necessidade concreta e consistente com o domínio.

## 4. Controllers e contratos HTTP

- Controllers usam `@RestController` e `@RequestMapping`; os recursos atuais incluem `/categorias`, `/acompanhamentos`, `/produtos` e `/enderecos`.
- Operações CRUD comuns usam `ControllerBase<Entidade, Requisicao, Resposta, Servico>`, que delega ao serviço e expõe `POST`, `GET`, `GET /{publicId}`, `PUT /{publicId}` e `DELETE /{publicId}`.
- Reutilize `ControllerBase` quando o recurso tiver CRUD convencional compatível. Crie métodos/rotas explícitos quando houver diferenças reais, como o fluxo de endereço associado ao usuário ou o catálogo de produtos.
- Controller traduz a entrada HTTP, chama o serviço e traduz o resultado para status/body. Não ponha regra de negócio, consulta JPA ou regra de propriedade de recurso no controller.
- Use `@RequestBody @Valid` para payloads validados e `@PathVariable` para identificadores da rota.
- Padrões atuais de resposta: criação retorna `201 Created`; leituras/atualizações retornam `200 OK`; exclusão retorna `204 No Content`.
- Os identificadores externos dos recursos são UUIDs `publicId`; não exponha o ID numérico interno da entidade em rotas públicas.
- Não adicione prefixo `/api` ou versão de API sem solicitação/decisão explícita: as rotas atuais não têm esse prefixo.
- Em endpoints novos, mantenha nomes e formato coerentes com os recursos existentes e atualize o contrato do consumidor/mobile quando necessário.

## 5. DTOs e validação

- Os contratos ficam em classes agrupadoras por recurso, por exemplo `ProdutoDtos`, `EnderecoDtos`, `CategoriaDtos` e `AcompanhamentoDtos`.
- O padrão existente usa `record` aninhados chamados `Requisicao` e `Resposta`; DTOs compostos específicos podem ser records adicionais no agrupador, como `ProdutoDtos.ProdutoCatalogo`.
- DTOs são contratos HTTP, não entidades. Não retorne entidades JPA de controllers/services usados pela API.
- Valide na borda HTTP com Jakarta Validation e `@Valid`; use constraints adequadas ao tipo: `@NotNull`, `@NotBlank`, `@NotEmpty`, `@Positive`, `@PositiveOrZero`, incluindo constraints nos elementos de coleções quando necessário.
- Não confie nos dados enviados pelo cliente para identidade do usuário, preço, total, status ou autorização. Derive identidade do JWT e calcule no servidor qualquer valor que afete cobrança.
- Campos opcionais devem permanecer opcionais; campos necessários ao domínio devem ser obrigatórios e receber validação explícita.
- Ao alterar/criar um DTO, verifique todos os consumidores e produtores do contrato, inclusive MapStruct, controller, serviço, testes e mobile.
- Não altere silenciosamente um contrato público existente: considere compatibilidade dos clientes.

## 6. Entidades e persistência

- Entidades JPA ficam em `entities`, normalmente anotadas com `@Entity`, `@Table`, getters/setters e construtores/builders Lombok.
- `EntidadeBase<Long>` fornece chave primária numérica interna e `publicId` UUID gerado pelo Hibernate. Use `publicId` para lookup exposto pela API.
- Relacionamentos e carregamento devem ser explícitos (`LAZY` é usado nos relacionamentos atuais). Não serialize entidades com relacionamentos lazy diretamente.
- Use `BigDecimal` para valores monetários; evite `float`/`double` para dinheiro.
- Defina propriedade do relacionamento e cascades conforme o ciclo de vida do domínio. Não adicione cascade ou `orphanRemoval` sem confirmar as consequências para dados associados.
- Não introduza entidade de pedido ou presuma que pedidos já são persistidos: o modelo atual tem `Produto`, `ProdutoTamanho`, `Acompanhamento`, `Categoria`, `Endereco` e `Usuario`, mas não há entidade/repositório/serviço/controller de pedidos.
- O enum `StatusPedidoEnum` existe, mas sua presença isolada não significa que haja fluxo de pedidos implementado.
- Configuração atual: `local` usa H2 em memória e `ddl-auto: create-drop`; `desenvolvimento` usa variáveis `DB_*`, Oracle e `ddl-auto: update`. Não coloque credenciais no código nem em arquivos versionados. Não altere perfil/banco como efeito colateral.
- `LocalConfig` só deve fornecer dados de demonstração sob `@Profile("local")`. Não use esse seed como migração nem como fonte de dados de produção.

## 7. Tradutores / mappers (MapStruct)

“Tradutor” é o nome adotado pelo projeto para mapper: converte contratos DTO e entidades persistidas.

- Interfaces ficam em `mappers`, usam `@Mapper(componentModel = "spring")` e normalmente estendem `TradutorBase<Entidade, Requisicao, Resposta>`.
- `TradutorBase` define conversões de um objeto, atualização in-place via `@MappingTarget` e assinaturas para conversão de listas.
- Use MapStruct para mapeamento repetitivo e explícito; não faça conversão de dados dentro de controller.
- Relacionamentos que exigem buscar entidade por UUID ou regra de domínio não devem ser “inventados” pelo MapStruct. Ignore o campo no mapper e resolva/reassocie no service, como categoria e acompanhamentos no `ProdutoServico`.
- Em atualização, preserve campos gerados/gerenciados pelo servidor (IDs, `publicId`, proprietário e relacionamentos protegidos) e atualize-os explicitamente no serviço quando apropriado.
- Use `@Mapping` para ignorar/projetar campos incompatíveis e `@Named`/`uses` quando houver conversões reutilizáveis entre propriedades.
- Mapeamentos manuais especializados podem ser métodos `default`/auxiliares no tradutor, como a projeção do catálogo; mantenha-os determinísticos e sem acesso a banco.
- Atenda novos warnings de propriedades não mapeadas causados pela alteração; não silencie warnings em massa sem intenção documentada.

## 8. Repositories

- Interfaces ficam em `repositories` e estendem `RepositorioBase<Entidade, Long>` quando a entidade herda de `EntidadeBase<Long>`.
- `RepositorioBase` estende `JpaRepository` e oferece `findByPublicId(UUID)`. Use esse padrão para encontrar recursos por identificador público.
- Prefira métodos derivados Spring Data para consultas simples e `@Query` JPQL para consultas que precisem de lógica expressa.
- Use `@Param` nomeado quando a JPQL recebe parâmetro.
- Defina `@EntityGraph` ou projeção quando uma resposta precisa de relacionamentos lazy, evitando N+1 e acesso fora da transação. Não faça fetch de associações sem necessidade.
- Repository cuida de persistência/consulta, não autorização, conversão HTTP ou regras de negócio.
- Não exponha IDs internos na assinatura pública da API só porque o repository recebe IDs de banco.

## 9. Services, transações e regras de negócio

- Serviços ficam em `services`, anotados com `@Service`; recebem repositórios e tradutores por injeção via construtor.
- `ServicoBase` centraliza CRUD genérico: conversão, persistência, lookup por `publicId` e exceção quando o registro não existe. Reutilize ou especialize esse fluxo em vez de duplicá-lo.
- Coloque regras de negócio, associação de entidades, autorização por método e garantia de propriedade de recursos no serviço.
- Delimite operações com `@Transactional`; use `@Transactional(readOnly = true)` para leituras que consultam/mapeiam entidades.
- Valide que UUIDs de relações solicitadas realmente existem; não aceite parcialmente coleções inválidas sem uma regra explícita.
- Em atualizações com coleções filhas, defina com clareza substituição/remoção e alinhe isso ao cascade/orphan-removal do modelo.
- Métodos de serviço chamados externamente pelo Spring podem usar `@PreAuthorize`. As regras de role devem estar no serviço, não depender exclusivamente do controller.
- `@PreAuthorize` em método `private` ou numa chamada interna/self-invocation não é interceptado pelo proxy Spring. Não use essa anotação como proteção nesses casos; faça a autorização num método público interceptado ou implemente a validação de domínio diretamente.
- Para recursos de usuário, obtenha a identidade do `sub` do JWT no limite confiável e passe-a para o serviço. O serviço deve verificar propriedade antes de buscar/alterar/excluir. Não confie num `userId` fornecido no body ou query pelo cliente.
- Roles Keycloak atualmente referenciadas incluem `ADMIN` e `COSTUMER`. `COSTUMER` é a grafia configurada no Keycloak deste projeto; não a “corrija” para `CUSTOMER` sem uma mudança coordenada no Keycloak e no código.
- Não coloque regra específica no serviço base genérico se só se aplica a um recurso.

## 10. Segurança e acesso

- `SecurityConfig` habilita method security e valida JWT como resource server.
- O padrão é negar acesso anônimo: `anyRequest().authenticated()`. Só declare `permitAll` para rotas públicas intencionais e específicas.
- As rotas públicas configuradas no código incluem documentação, console H2, catálogo de produtos e listagem de categorias. Confirme `SecurityConfig` antes de alterar ou documentar a lista, pois ela pode evoluir.
- Papéis são convertidos de `realm_access.roles` para authorities `ROLE_<nome>` e combinados com authorities padrão JWT. Use expressões Spring `hasRole`/`hasAnyRole` como nos serviços existentes.
- `permitAll` de um endpoint não substitui controles de método para outras operações do mesmo recurso.
- Não desative autenticação, validação de emissor/tempo, CSRF/headers ou controle de acesso para “fazer funcionar” sem entender o impacto e cobrir com testes.
- Evite revelar se um recurso de outro usuário existe; siga a convenção do serviço de tratar ausência e falta de propriedade de forma indistinguível quando aplicável.
- Configuração de CORS vive em `CorsConfig`. Se o cliente mudar de origem, atualize a allowlist com origens exatas; não introduza wildcard amplo sem justificativa.

## 11. Exceções e respostas de erro

- Exceções de domínio ficam em `exceptions`.
- `EntidadeNaoEncontradaException` representa recurso inexistente e é tratada por `GlobalExceptionHandler` com HTTP `404 Not Found` e `ProblemDetail`.
- Não use `400 Bad Request` para recurso que não existe; reserve 4xx apropriado para entrada inválida, não autorizado/proibido e conflitos, conforme a causa.
- Ao adicionar tratamento global, não capture `Exception` indiscriminadamente nem esconda falhas como respostas de sucesso.
- Preserve mensagens de erro úteis sem revelar segredos, tokens ou detalhes internos.
- O handler atual cobre `EntidadeNaoEncontradaException`; confira os handlers existentes antes de adicionar um novo para evitar conflito ou respostas inconsistentes.

## 12. Endpoints/estado funcional conhecido

As rotas exatas e permissões devem ser confirmadas nos controllers/services. No estado observado:

- Categorias e acompanhamentos usam CRUD de `ControllerBase`; operações de administração são protegidas no serviço com `ADMIN`.
- Produtos usam CRUD mais `/produtos/catalogo` e `/produtos/catalogo/categoria/{categoriaPublicId}`. O catálogo expõe produto, categoria, tamanhos e acompanhamentos; operações de escrita são administrativas.
- Tamanhos de produto têm CRUD próprio em `/produto-tamanhos`, com `ProdutoTamanhoDtos.Requisicao` referenciando o produto pelo `publicId`. O serviço associa o tamanho ao produto; as operações desse recurso exigem `ADMIN`. Os tamanhos continuam sendo retornados aninhados no catálogo de produtos.
- Endereços usam `/enderecos`, `/enderecos/usuario` e `/enderecos/{publicId}`. O `sub` do JWT é usado para associar/filtrar endereços; acesso individual verifica proprietário e permite ADMIN conforme o serviço.
- Não há fluxo persistido de pedidos, checkout, pagamento, cupom, frete ou estoque implementado no backend observado. Não crie clients para esses recursos como se os endpoints já existissem.

## 13. Configuração e segredos

- Configuração comum em `src/main/resources/application.yaml`; perfis em `application-local.yaml` e `application-desenvolvimento.yaml`.
- O `.env` é importado opcionalmente e ignorado pelo Git; nomes de variáveis são contratos de configuração, não valores para copiar para código.
- Nunca leia, copie ou imprima valores de credenciais/wallet em documentação ou resposta. Use placeholders e variáveis de ambiente.
- Não altere dependências, versões do Spring, plugins ou configuração de build sem necessidade da tarefa.
- A configuração local não deve ser confundida com defaults seguros de produção.

## 14. Testes e validação

- Testes ficam em `src/test/java`, espelhando o pacote de produção.
- Use JUnit 5 e as dependências de teste Spring declaradas no `pom.xml`.
- O teste atual usa `@SpringBootTest` e valida inicialização e o contrato do catálogo com os dados do perfil local. Não confunda este teste de contexto com cobertura ampla de API.
- Para regra nova, acrescente testes focados: casos válidos, inválidos, autorização e isolamento entre usuários quando aplicável. Para HTTP, prefira testes que exercitem o contrato do controller; para persistência, exercite constraints e relacionamentos.
- Rode `.\mvnw.cmd test` após alterações Java/DTO/JPA/configuração. Typecheck/lint de mobile só se o contrato tiver sido alterado no repositório mobile.
- Verifique também `git diff --check`. Não reverta alterações pré-existentes da worktree para fazer os testes passarem.

## 15. Convenções de código

- Siga formatação, idioma, nomes e organização existentes no arquivo/pacote editado.
- Classes e métodos Java seguem `PascalCase`/`camelCase`; nomes de recursos e campos seguem os contratos já existentes.
- Mensagens destinadas ao usuário do backend podem estar em português, conforme as classes atuais.
- Prefira construtor explícito/injeção por construtor; não introduza field injection.
- Evite imports não usados, casts não verificados, comentários que repetem o código e dependências novas sem necessidade.
- Não renomeie APIs, propriedades de JSON, enums, papéis ou tabelas casualmente; essas alterações afetam banco, Keycloak e app mobile.

## 16. Limites deste documento

Este guia não é prova de que todo padrão existente esteja perfeito nem uma especificação de funcionalidades futuras. Há classes e contratos que evoluem, warnings de compilador e áreas com pouca cobertura de testes. Para qualquer dúvida:

1. Consulte o código atual e seus testes.
2. Preserve comportamento existente salvo pedido explícito.
3. Identifique lacunas como lacunas — não as preencha com suposições.
4. Se uma decisão de domínio estiver ausente, peça esclarecimento ou explicite a decisão antes de implementar.
