# Relato de Construção do MVP

## Introdução

Este documento apresenta o processo de construção do MVP do Sistema de Controle Financeiro para pequenas organizações, desenvolvido como protótipo funcional da disciplina Prática Profissional Supervisionada, do curso de Análise e Desenvolvimento de Sistemas.

O sistema foi planejado para demonstrar a funcionalidade central da proposta tecnológica: organizar informações financeiras básicas, funcionários, contas a pagar e vencimentos próximos em uma aplicação desktop simples, local e demonstrável.

## Retomada da Proposta da Nota 1

Na Nota 1, a proposta definiu a necessidade de melhorar a gestão financeira de pequenas organizações, que frequentemente controlam pagamentos, funcionários e vencimentos por meio de planilhas ou anotações manuais. Esse processo pode gerar atrasos, perda de informações, dificuldade de acompanhamento e pouca previsibilidade sobre compromissos financeiros.

A solução proposta foi um sistema desktop de controle financeiro, com banco de dados local, interface amigável e recursos suficientes para apoiar a rotina básica de gestão.

## Planejamento do MVP

O MVP foi planejado com foco nas funcionalidades essenciais para validar a proposta:

- Login de usuário.
- Cadastro de funcionários.
- Cadastro de contas a pagar.
- Visualização de vencimentos próximos.
- Dashboard financeiro básico.
- Tela explicativa sobre o MVP.

A escolha foi desenvolver uma aplicação desktop local, evitando dependência de servidor web, localhost, MySQL ou configurações externas complexas. Assim, o protótipo fica mais simples de demonstrar em ambiente acadêmico.

## Decisões Tomadas

As principais decisões técnicas foram:

- Java 17 como linguagem principal, por ser robusta e adequada à disciplina.
- JavaFX para construir uma interface desktop moderna.
- SQLite como banco local, por dispensar instalação de servidor.
- JDBC para comunicação direta com o banco.
- Maven para gerenciamento de dependências e execução.
- Arquitetura MVC para separar responsabilidades.
- CSS para padronizar identidade visual, cores, tabelas, botões e cards.

Também foi definido que o banco `controle_financeiro.db` seria criado automaticamente na primeira execução, incluindo as tabelas necessárias e um usuário administrador padrão.

## Desenvolvimento Realizado

O projeto foi organizado em camadas:

- `model`: entidades `Usuario`, `Funcionario` e `Conta`.
- `dao`: classes responsáveis pelo acesso ao SQLite.
- `controller`: regras de validação e conexão entre telas e dados.
- `view`: telas JavaFX programadas sem FXML.
- `database`: criação automática do banco e tabelas.
- `util`: alertas, datas e validações.

Foram implementadas as telas de login, dashboard, funcionários, contas e sobre o MVP. O sistema permite cadastrar, editar, excluir, pesquisar e listar registros. O dashboard calcula indicadores em tempo real com base nos dados salvos no SQLite.

## Testes e Experimentos

Durante a construção, os testes foram concentrados nos fluxos principais:

- Execução do projeto via Maven.
- Criação automática do banco SQLite.
- Login com usuário padrão.
- Cadastro de funcionários.
- Cadastro de contas pendentes e pagas.
- Atualização dos indicadores do dashboard.
- Pesquisa por nome, cargo, descrição e categoria.
- Validação de campos obrigatórios.
- Confirmação antes de exclusões.

Também foram ajustados estilos visuais e espaçamentos para tornar a demonstração mais clara e profissional.

## Dificuldades Encontradas

As principais dificuldades previstas e tratadas foram:

- Garantir que o sistema rodasse localmente sem banco externo.
- Manter a separação MVC mesmo usando JavaFX sem FXML.
- Validar valores monetários digitados pelo usuário.
- Exibir datas salvas em formato ISO no banco de forma amigável na interface.
- Criar uma interface simples, mas com aparência moderna.

## Soluções Aplicadas

Para resolver esses pontos, o projeto usa:

- `DatabaseManager` para criar tabelas e inserir o usuário admin automaticamente.
- DAOs isolados para centralizar comandos SQL.
- Controllers para validações e ações das telas.
- `DateUtil` para conversão de datas.
- `ValidationUtil` para validação e leitura de valores monetários.
- CSS para padronizar visual e melhorar a experiência do usuário.

## O Que Já Funciona

O MVP já possui:

- Login funcional.
- Banco SQLite local criado automaticamente.
- Usuário administrador padrão.
- CRUD completo de funcionários.
- CRUD completo de contas.
- Pesquisa em funcionários e contas.
- Dashboard com indicadores financeiros.
- Lista de contas pendentes vencendo nos próximos 7 dias.
- Tela institucional "Sobre o MVP".
- Documentação de execução e entrega.

## O Que Ainda Pode Evoluir

Como melhorias futuras, podem ser desenvolvidos:

- Criptografia de senhas.
- Cadastro de novos usuários.
- Controle de permissões por perfil.
- Relatórios em PDF.
- Gráficos de despesas por categoria.
- Exportação para Excel.
- Backup automático do banco.
- Cadastro de receitas e fluxo de caixa completo.

## Aprendizados da Equipe

O desenvolvimento do MVP permitiu consolidar conhecimentos de Java, JavaFX, SQLite, JDBC, Maven e arquitetura MVC. Também reforçou a importância de organizar o código por responsabilidades, documentar decisões e construir um protótipo que seja simples de executar e claro para demonstração.

Além da parte técnica, o projeto mostrou a relevância de alinhar funcionalidades com o problema real identificado na proposta, evitando recursos desnecessários nesta etapa inicial.

## Conclusão

O SistemaFinanceiroMVP atende ao objetivo de demonstrar uma solução funcional para controle financeiro básico de pequenas organizações. O protótipo possui login, cadastros, persistência local, dashboard e visual profissional, fornecendo evidências suficientes para apresentação acadêmica e validação da proposta tecnológica.
