# Checklist de Avaliação

## 1. Alinhamento com a Proposta

- [x] O projeto implementa um Sistema de Controle Financeiro para pequenas organizações.
- [x] O MVP aborda pagamentos, funcionários, vencimentos e previsões financeiras básicas.
- [x] A solução se conecta diretamente ao problema identificado na Nota 1.
- [x] A tela "Sobre o MVP" explica problema, solução, tecnologias e evolução futura.

## 2. Protótipo Funcional

- [x] Login funcional com usuário padrão `admin` e senha `123456`.
- [x] Banco SQLite criado automaticamente.
- [x] Cadastro de funcionários implementado.
- [x] Edição de funcionários implementada.
- [x] Exclusão de funcionários com confirmação.
- [x] Pesquisa de funcionários por nome ou cargo.
- [x] Cadastro de contas a pagar implementado.
- [x] Edição de contas implementada.
- [x] Exclusão de contas com confirmação.
- [x] Pesquisa de contas por descrição ou categoria.
- [x] Dashboard com indicadores financeiros.
- [x] Lista de vencimentos dos próximos 7 dias.

## 3. Relato do Processo

- [x] Existe arquivo `RELATO_CONSTRUCAO.md`.
- [x] O relato apresenta introdução.
- [x] O relato retoma a proposta da Nota 1.
- [x] O relato descreve planejamento, decisões e desenvolvimento.
- [x] O relato registra testes, dificuldades, soluções e aprendizados.
- [x] O relato indica melhorias futuras.

## 4. Estrutura Lógica

- [x] Projeto Maven com `pom.xml`.
- [x] Código organizado em arquitetura MVC.
- [x] Camada `model` criada.
- [x] Camada `dao` criada.
- [x] Camada `controller` criada.
- [x] Camada `view` criada.
- [x] Classe de banco `DatabaseManager` criada.
- [x] Utilitários para alertas, datas e validações.
- [x] CSS separado em `src/main/resources/styles/app.css`.

## 5. Evidências de Desenvolvimento

- [x] Código-fonte completo.
- [x] Banco SQLite gerado automaticamente na execução.
- [x] README com instruções de execução.
- [x] Checklist de avaliação.
- [x] Relato de construção.
- [x] Telas prontas para captura de prints.
- [x] Projeto pronto para abrir no VS Code.

## Comando de Execução

```powershell
.\mvnw.cmd clean javafx:run
```

Alternativa para máquinas com Maven instalado:

```powershell
mvn clean javafx:run
```

## Login para Demonstração

```text
Usuário: admin
Senha: 123456
```
