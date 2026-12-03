# Instruções para agentes neste repositório

Antes de responder perguntas técnicas ou alterar código neste repositório, leia `CONTEXT.md` na raiz e siga-o como guia de arquitetura e contratos.

Antes de implementar, confira as classes e testes existentes; não invente endpoints, modelos, roles, campos ou regras que não estejam no código ou na solicitação. Se o guia divergir do código atual, confirme a situação no código/testes, preserve o comportamento existente e atualize o guia apenas se a convenção realmente mudou.

Depois de qualquer alteração Java, rode `.\mvnw.cmd test`; mantenha alterações preexistentes e não exponha segredos.
