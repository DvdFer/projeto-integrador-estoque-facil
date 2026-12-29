# Projeto Integrador Senac — Estoque Fácil
Entrega organizada por etapa, com projetos independentes e documentação.

## Conteúdo
- `Etapa_6_Java_Desktop`: núcleo Java/Maven, separação SOLID, relatório e documento de requisitos.
- `Etapa_7_Testes_JUnit`: projeto Maven com JUnit 5 e plano de testes.
- `Etapa_8_Frontend`: wireframe descritivo e protótipo HTML/CSS/JS.
- `Etapa_9_Spring_Web`: aplicação Spring Boot REST + JPA + H2, front-end integrado e modelo de evidências.

## Ambiente recomendado
JDK 17, Apache Maven 3.8+, NetBeans 17 ou superior e navegador moderno. A Etapa 9 baixa dependências Maven na primeira execução.

## Execução resumida
1. Etapa 6: abrir o projeto Maven no NetBeans e executar `br.com.senac.estoque.ui.ConsoleApp`.
2. Etapa 7: na pasta do projeto, executar `mvn test`.
3. Etapa 8: abrir `Etapa_8_Frontend/index.html` no navegador.
4. Etapa 9: executar `mvn spring-boot:run` dentro de `Etapa_9_Spring_Web` e acessar `http://localhost:8080`.

## GitHub — procedimento para evidências reais
1. Criar um repositório no GitHub com nome `projeto-integrador-estoque-facil`.
2. Na raiz descompactada deste pacote, executar:
   `git init`
   `git add .`
   `git commit -m "Entrega do Projeto Integrador - etapas 6 a 9"`
   `git branch -M main`
   `git remote add origin https://github.com/SEU_USUARIO/projeto-integrador-estoque-facil.git`
   `git push -u origin main`
3. Substituir `SEU_USUARIO` pelo usuário real da conta.
4. Capturar a página do repositório, a árvore de pastas e o histórico de commits. Anexar as capturas nos documentos de evidências. Nenhum link, commit ou print de GitHub foi simulado.

## Observações importantes
- A Etapa 6 foi criada do zero, pois não foi fornecido projeto desktop anterior.
- O protótipo da Etapa 8 usa dados em memória; a Etapa 9 integra a interface à API REST e persiste no H2.
- O escopo acadêmico contempla gestão de produtos/estoque e a regra isolada de cálculo de venda; não implementa ciclo completo de vendas.
- Antes da entrega, preencher identificação do aluno, executar os projetos/testes no ambiente local e anexar evidências reais.
