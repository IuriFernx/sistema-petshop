-- Execute este script dentro do banco prova_2
CREATE EXTENSION IF NOT EXISTS pgcrypto;  -- criptografia das senhas

CREATE TABLE funcionario (
    id_fun    SERIAL PRIMARY KEY,
    nome_fun  VARCHAR(100) NOT NULL,
    cpf_fun   VARCHAR(20),
    login_fun VARCHAR(50)  NOT NULL UNIQUE,
    senha_fun VARCHAR(100) NOT NULL,
    tipo_fun  VARCHAR(20)  NOT NULL
);

CREATE TABLE cadastroresponsavel (
    id_dono       SERIAL PRIMARY KEY,
    nome_dono     VARCHAR(100) NOT NULL,
    telefone_dono INTEGER,
    cpf           VARCHAR(20),
    rua           VARCHAR(100),
    cidade        VARCHAR(100),
    bairro        VARCHAR(100),
    numero        INTEGER
);

CREATE TABLE cadastroanimal (
    id_animal SERIAL PRIMARY KEY,
    nome      VARCHAR(100) NOT NULL,
    especie   VARCHAR(50),
    raca      VARCHAR(50),
    sexo      VARCHAR(20),
    cor       VARCHAR(30),
    porte     VARCHAR(20),
    idade     INTEGER,
    peso      INTEGER,
    data_nasc VARCHAR(20),
    id_dono   INTEGER REFERENCES cadastroresponsavel (id_dono)
);

CREATE TABLE produto (
    id_produto   SERIAL PRIMARY KEY,
    nome_produto VARCHAR(100) NOT NULL,
    codigo       VARCHAR(50),
    descricao    VARCHAR(255),
    preco        DOUBLE PRECISION
);

CREATE TABLE vendas (
    id_venda  SERIAL PRIMARY KEY,
    dat_venda DATE,
    val_venda DOUBLE PRECISION,
    id_dono   INTEGER REFERENCES cadastroresponsavel (id_dono)
);

CREATE TABLE venda_produto (
    id_venda   INTEGER REFERENCES vendas (id_venda),
    id_produto INTEGER REFERENCES produto (id_produto),
    val_venda  DOUBLE PRECISION,
    qtd_prod   INTEGER
);

-- Primeiro acesso: login admin, senha admin123
INSERT INTO funcionario (nome_fun, cpf_fun, login_fun, senha_fun, tipo_fun)
VALUES ('ADMIN', '00000000000', 'admin', crypt('admin123', gen_salt('bf', 8)), 'ADMINISTRADOR');
