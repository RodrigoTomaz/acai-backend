# Instruções para Gemini

Antes de responder perguntas técnicas ou alterar código neste repositório:

1. Leia `CONTEXT.md` na raiz e siga-o como referência de arquitetura, padrões e contratos.
2. Leia `AGENTS.md` e aplique também as instruções gerais para agentes.
3. Confira o código e os testes atuais antes de propor ou implementar mudanças. Não invente endpoints, modelos, campos, roles ou regras de negócio.
4. Preserve alterações locais preexistentes e nunca exponha credenciais ou outros segredos.
5. Depois de alterar código Java, execute `.\mvnw.cmd test`.

Se `CONTEXT.md` divergir do código atual, confirme o comportamento no código e nos testes; atualize o contexto somente quando uma convenção realmente mudar.
