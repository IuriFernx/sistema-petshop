# Sistema de Veterinária - Pet Lovers

Aplicação desktop em Java (Swing) com banco de dados PostgreSQL. Projeto acadêmico.

## Funcionalidades

- 🔐 Login de funcionários, com senha criptografada no banco
- 👨‍💼 Cadastro de funcionários
- 🐾 Cadastro de responsáveis e animais
- 📦 Cadastro de produtos
- 🛒 Registro de vendas
- 📊 Relatórios de vendas e de responsáveis (JasperReports)

## Tecnologias

![Java](https://img.shields.io/badge/Java_8-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Swing](https://img.shields.io/badge/Swing-5382A1?style=for-the-badge)
![JDBC](https://img.shields.io/badge/JDBC-007396?style=for-the-badge)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-4169E1?style=for-the-badge&logo=postgresql&logoColor=white)
![JasperReports](https://img.shields.io/badge/JasperReports_5.6.0-C8102E?style=for-the-badge)
![NetBeans](https://img.shields.io/badge/NetBeans-1B6AC6?style=for-the-badge&logo=apachenetbeanside&logoColor=white)

## Como executar
1. Instale o JDK 8, o NetBeans e o PostgreSQL.
2. Crie o banco `prova_2` e execute `database/schema.sql`.
3. Ajuste usuário e senha em `DAO/ConexaoDAO.java`, se necessário.
4. Confira se os `.jar` estão na pasta `lib`.
5. Abra o projeto no NetBeans e use *Clean and Build* e *Run*.

### Primeiro usuário

Execute o comando abaixo no banco de dados PostgreSQL para criar o primeiro usuário administrador:

```sql
CREATE EXTENSION IF NOT EXISTS pgcrypto;

INSERT INTO funcionario (nome_fun, cpf_fun, login_fun, senha_fun, tipo_fun)
VALUES ('ADMIN', '00000000000', 'admin', crypt('admin123', gen_salt('bf', 8)), 'ADMINISTRADOR');
```

**Dados de acesso do administrador:**

- **Login:** `admin`
- **Senha:** `admin123`
- **Tipo:** `ADMINISTRADOR`

**Observação:** A extensão `pgcrypto` é necessária para gerar a senha criptografada. Altere a senha padrão após o primeiro acesso.
