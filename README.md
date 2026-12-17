# Sistema Pet Shop - Pet Lovers

Aplicação desktop em Java (Swing) com banco de dados PostgreSQL. Projeto acadêmico.

## Funcionalidades
- Login de funcionários, com senha criptografada no banco
- Cadastro de funcionários
- Cadastro de responsáveis e animais
- Cadastro de produtos
- Registro de vendas
- Relatórios de vendas e de responsáveis (JasperReports)

## Tecnologias
Java 8, Swing, JDBC, PostgreSQL, JasperReports 5.6.0 e NetBeans.

## Estrutura
    src/br/com/prova_1/
      VIEW/   telas
      CTR/    controladores
      DAO/    acesso ao banco
      dto/    objetos de dados
      rels/   relatórios
    src/imagens/   ícones e imagens
    database/      script do banco
    lib/           bibliotecas (.jar)

## Como executar
1. Instale o JDK 8, o NetBeans e o PostgreSQL.
2. Crie o banco `prova_2` e execute `database/schema.sql`.
3. Ajuste usuário e senha em `DAO/ConexaoDAO.java`, se necessário.
4. Confira se os `.jar` estão na pasta `lib`.
5. Abra o projeto no NetBeans e use *Clean and Build* e *Run*.

### Primeiro usuário
    CREATE EXTENSION IF NOT EXISTS pgcrypto;
    INSERT INTO funcionario (nome_fun, cpf_fun, login_fun, senha_fun, tipo_fun)
    VALUES ('ADMIN', '00000000000', 'admin', crypt('troque-esta-senha', gen_salt('bf', 8)), 'ADMINISTRADOR');
