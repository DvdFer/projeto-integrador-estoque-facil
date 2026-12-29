# Etapa 9 — Sistema Web
## Requisitos
Java 17+, Maven 3.8+ e NetBeans com suporte a Maven. Internet na primeira compilação para baixar dependências.
## Executar
Abra o projeto Maven no NetBeans e execute `GestaoEstoqueApplication`, ou rode `mvn spring-boot:run`. Acesse http://localhost:8080.
## API
- GET `/api/produtos` — lista
- GET `/api/produtos/{id}` — consulta
- POST `/api/produtos` — cria JSON `{"nome":"Mouse","preco":49.90,"quantidade":12}`
- PUT `/api/produtos/{id}` — atualiza com o mesmo JSON
- DELETE `/api/produtos/{id}` — exclui
H2 persistente em `./data/estoque`; console em `/h2-console` (JDBC URL `jdbc:h2:file:./data/estoque`, usuário `sa`, senha vazia).
## Limitações deliberadas
Aplicação acadêmica demonstrativa: sem autenticação/autorização, sem controle concorrente avançado e sem módulo de vendas completo. Não publicar em produção sem implementar segurança, auditoria e políticas de backup.
