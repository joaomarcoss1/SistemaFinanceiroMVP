# SistemaFinanceiroMVP

MVP desktop acadêmico de controle financeiro para pequenas organizações, desenvolvido em Java 17, JavaFX, SQLite, JDBC, Maven e arquitetura MVC.

O objetivo do sistema é demonstrar, de forma funcional e apresentável, uma solução para centralizar funcionários, contas a pagar, vencimentos próximos e indicadores financeiros básicos.

## Funcionalidades

- Login com usuário padrão.
- Criação automática do banco SQLite `controle_financeiro.db`.
- Cadastro, edição, exclusão, pesquisa e listagem de funcionários.
- Cadastro, edição, exclusão, pesquisa e listagem de contas a pagar.
- Dashboard com total de funcionários, contas cadastradas, contas pendentes, valor pendente e vencimentos dos próximos 7 dias.
- Tela "Sobre o MVP" com explicação acadêmica da proposta.
- Interface moderna com JavaFX, CSS, menu lateral, cards, tabelas e transições suaves.

## Tecnologias Utilizadas

- Java 17 ou superior
- JavaFX
- SQLite
- JDBC
- Maven
- CSS
- Arquitetura MVC

## Login Padrão

- Usuário: `admin`
- Senha: `123456`
- Perfil: `Administrador`

## Como Executar no VS Code

1. Abra a pasta `SistemaFinanceiroMVP` no VS Code.
2. Instale a extensão **Extension Pack for Java**.
3. Se não tiver Maven instalado, use o arquivo `mvnw.cmd` incluído no projeto.
4. Abra o terminal integrado do VS Code.
5. Execute:

```powershell
.\mvnw.cmd clean javafx:run
```

6. Faça login com:

```text
Usuário: admin
Senha: 123456
```

## Como Executar pelo Terminal

Entre na pasta do projeto:

```powershell
cd SistemaFinanceiroMVP
```

Execute:

```powershell
.\mvnw.cmd clean javafx:run
```

Na primeira execução, o arquivo `controle_financeiro.db` será criado automaticamente na raiz do projeto.

Se o Maven já estiver instalado e configurado no PATH, também é possível executar:

```powershell
mvn clean javafx:run
```

## Estrutura de Pastas

```text
SistemaFinanceiroMVP/
├── pom.xml
├── README.md
├── RELATO_CONSTRUCAO.md
├── CHECKLIST_AVALIACAO.md
├── mvnw.cmd
├── .mvn/
├── .vscode/
├── src/
│   └── main/
│       ├── java/
│       │   └── br/uema/sistemafinanceiro/
│       │       ├── Main.java
│       │       ├── app/
│       │       ├── database/
│       │       ├── model/
│       │       ├── dao/
│       │       ├── controller/
│       │       ├── view/
│       │       └── util/
│       └── resources/
│           ├── styles/
│           └── assets/
```

## Como Demonstrar o MVP para o Tutor

1. Abrir o sistema e mostrar a tela de login.
2. Entrar com `admin` e `123456`.
3. Mostrar o menu lateral e a tela inicial do dashboard.
4. Cadastrar dois ou três funcionários.
5. Cadastrar contas com status `Pendente` e `Pago`, incluindo uma conta com vencimento nos próximos 7 dias.
6. Voltar ao dashboard e clicar em `Atualizar`.
7. Mostrar os cards e a tabela de vencimentos próximos.
8. Demonstrar edição, exclusão com confirmação e pesquisa.
9. Abrir a tela "Sobre o MVP" para relacionar o sistema com a proposta acadêmica.
10. Mostrar que o banco `controle_financeiro.db` foi criado automaticamente.

## Prints Sugeridos para o Relatório

- Tela de login.
- Dashboard antes e depois dos cadastros.
- Tela de cadastro de funcionários.
- Tela de cadastro de contas.
- Confirmação de exclusão.
- Arquivo `controle_financeiro.db` na raiz do projeto.
- Estrutura MVC no VS Code.

## Problemas Comuns

Se aparecer a mensagem `mvn não é reconhecido`, execute o comando com o wrapper:

```powershell
.\mvnw.cmd clean javafx:run
```

Se a primeira execução demorar, é normal: o Maven e as dependências JavaFX/SQLite podem ser baixados automaticamente.

## Possíveis Melhorias Futuras

- Criptografia de senhas.
- Controle de permissões por perfil.
- Relatórios em PDF.
- Gráficos financeiros.
- Backup e restauração do banco.
- Filtros por período, status e categoria.
- Exportação para planilha.
- Cadastro de receitas para fluxo de caixa completo.
