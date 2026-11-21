# CadastroPessoa – Produtos e Vendas

Projeto Java Swing + MySQL desenvolvido para o trabalho prático de Programação I – UEMG, Unidade Passos (2026/02).

## Funcionalidades implementadas

- Cadastro, listagem, navegação, atualização e exclusão de produtos.
- Associação obrigatória de produto a fornecedor Pessoa Jurídica.
- Tela de vendas com seleção de cliente Pessoa Física e produtos.
- Inclusão e remoção de itens, cálculo de subtotal e total.
- Verificação de estoque ao adicionar itens.
- Finalização da venda em transação JDBC: grava venda, itens e baixa de estoque; rollback em caso de falha.
- Consultas e comandos SQL com `PreparedStatement`.

## Requisitos

- JDK compatível com a configuração do projeto (Java 18).
- Apache NetBeans.
- MySQL Server.
- Driver MySQL Connector/J incluído em `src/lib/mysql-connector-java-8.0.11.jar`.

## Configuração do banco

1. Configure usuário e senha do MySQL em `src/cadastropessoa/Conexao.java` (constantes `USER` e `PASS`).
2. Se estiver criando a base do zero, execute o arquivo `banco_dados.sql` completo no MySQL Workbench.
3. Se a base `cadastro_pessoa` já existe (como no projeto feito em aula), execute somente o bloco final do arquivo, a partir de `-- Tabelas adicionadas para o trabalho prático`, uma única vez. Esse bloco usa `IF NOT EXISTS`.
4. O bloco cria `produto`, `venda` e `item_venda`, preservando as tabelas de pessoas existentes.
4. Abra o projeto no NetBeans e execute a classe principal `cadastropessoa.CadastroPessoa`.

## Acesso às telas

No menu **Comercial**, escolha **Cadastro de produtos** ou **Vendas**. Cadastre primeiro Pessoas Jurídicas (fornecedores) e Pessoas Físicas (clientes), usando as telas já existentes.

## Integrantes e participação

Preencher antes da entrega com os nomes completos e a participação real de cada integrante:

- Integrante 1 – Nome completo: ____________________ – Atividades: ____________________
- Integrante 2 – Nome completo: ____________________ – Atividades: ____________________
- Integrante 3 – Nome completo: ____________________ – Atividades: ____________________
- Integrante 4 – Nome completo: ____________________ – Atividades: ____________________
- Integrante 5 – Nome completo: ____________________ – Atividades: ____________________

## Observações

O histórico de commits deve ser feito por cada integrante em sua própria conta Git, conforme a orientação do professor. Não foi criado histórico de commits fictício.
