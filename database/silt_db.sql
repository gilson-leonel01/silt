DROP DATABASE IF EXISTS silt_db;
CREATE DATABASE silt_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE silt_db;

CREATE TABLE usuarios (
    id_usuario INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(120) NOT NULL,
    username VARCHAR(50) NOT NULL UNIQUE,
    senha VARCHAR(255) NOT NULL,
    perfil ENUM('ADMINISTRADOR', 'OPERADOR_LOGISTICA', 'TESOUREIRO') NOT NULL,
    estado ENUM('ATIVO', 'INATIVO') DEFAULT 'ATIVO',
    criado_em DATETIME DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE fornecedores (
    id_fornecedor INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(150) NOT NULL,
    nif VARCHAR(50),
    telefone VARCHAR(30),
    email VARCHAR(120),
    endereco VARCHAR(255),
    estado ENUM('ATIVO', 'INATIVO') DEFAULT 'ATIVO',
    criado_em DATETIME DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE clientes_departamentos (
    id_cliente_departamento INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(150) NOT NULL,
    tipo ENUM('CLIENTE', 'DEPARTAMENTO') NOT NULL,
    telefone VARCHAR(30),
    email VARCHAR(120),
    endereco VARCHAR(255),
    estado ENUM('ATIVO', 'INATIVO') DEFAULT 'ATIVO',
    criado_em DATETIME DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE produtos (
    id_produto INT AUTO_INCREMENT PRIMARY KEY,
    codigo VARCHAR(50) NOT NULL UNIQUE,
    nome VARCHAR(150) NOT NULL,
    categoria VARCHAR(100),
    unidade_medida VARCHAR(30) DEFAULT 'UN',
    quantidade_stock DECIMAL(10,2) DEFAULT 0,
    stock_minimo DECIMAL(10,2) DEFAULT 0,
    preco_unitario DECIMAL(15,2) DEFAULT 0,
    estado ENUM('ATIVO', 'INATIVO') DEFAULT 'ATIVO',
    criado_em DATETIME DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE categorias_financeiras (
    id_categoria INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    tipo ENUM('RECEITA', 'DESPESA') NOT NULL,
    estado ENUM('ATIVO', 'INATIVO') DEFAULT 'ATIVO',
    UNIQUE KEY uk_categoria_tipo (nome, tipo)
);

CREATE TABLE movimentos_stock (
    id_movimento INT AUTO_INCREMENT PRIMARY KEY,
    id_produto INT NOT NULL,
    id_fornecedor INT NULL,
    id_cliente_departamento INT NULL,
    id_usuario INT NOT NULL,
    tipo_movimento ENUM('ENTRADA', 'SAIDA', 'AJUSTE') NOT NULL,
    quantidade DECIMAL(10,2) NOT NULL,
    valor_unitario DECIMAL(15,2) DEFAULT 0,
    valor_total DECIMAL(15,2) DEFAULT 0,
    data_movimento DATETIME DEFAULT CURRENT_TIMESTAMP,
    observacao TEXT,
    CONSTRAINT fk_movimento_produto FOREIGN KEY (id_produto) REFERENCES produtos(id_produto),
    CONSTRAINT fk_movimento_fornecedor FOREIGN KEY (id_fornecedor) REFERENCES fornecedores(id_fornecedor),
    CONSTRAINT fk_movimento_cliente_departamento FOREIGN KEY (id_cliente_departamento) REFERENCES clientes_departamentos(id_cliente_departamento),
    CONSTRAINT fk_movimento_usuario FOREIGN KEY (id_usuario) REFERENCES usuarios(id_usuario)
);

CREATE TABLE movimentos_financeiros (
    id_movimento_financeiro INT AUTO_INCREMENT PRIMARY KEY,
    id_categoria INT NULL,
    id_usuario INT NOT NULL,
    tipo ENUM('RECEITA', 'DESPESA') NOT NULL,
    valor DECIMAL(15,2) NOT NULL,
    forma_pagamento ENUM('DINHEIRO', 'TRANSFERENCIA', 'MULTICAIXA', 'OUTRO') DEFAULT 'DINHEIRO',
    entidade VARCHAR(150),
    descricao TEXT,
    origem_referencia VARCHAR(100),
    data_movimento DATETIME DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_financeiro_categoria FOREIGN KEY (id_categoria) REFERENCES categorias_financeiras(id_categoria),
    CONSTRAINT fk_financeiro_usuario FOREIGN KEY (id_usuario) REFERENCES usuarios(id_usuario)
);

INSERT INTO usuarios (nome, username, senha, perfil) VALUES
('Administrador do Sistema', 'admin', 'admin123', 'ADMINISTRADOR'),
('Operador Logístico', 'logistica', '12345', 'OPERADOR_LOGISTICA'),
('Tesoureiro', 'tesouraria', '12345', 'TESOUREIRO');

INSERT INTO categorias_financeiras (nome, tipo, estado) VALUES
('Compra de Produtos', 'DESPESA', 'ATIVO'),
('Transporte', 'DESPESA', 'ATIVO'),
('Manutenção', 'DESPESA', 'ATIVO'),
('Pagamento a Fornecedor', 'DESPESA', 'ATIVO'),
('Venda de Produtos', 'RECEITA', 'ATIVO'),
('Recebimento de Cliente', 'RECEITA', 'ATIVO'),
('Saldo Inicial', 'RECEITA', 'ATIVO');

INSERT INTO fornecedores (nome, nif, telefone, email, endereco) VALUES
('Fornecedor Geral Lda', '5000000000', '923000000', 'fornecedor@email.com', 'Luanda'),
('Tech Angola Lda', '5417000012', '923456789', 'comercial@techangola.co.ao', 'Luanda');

INSERT INTO clientes_departamentos (nome, tipo, telefone, email, endereco) VALUES
('Departamento Administrativo', 'DEPARTAMENTO', '924000000', 'admin@instituicao.com', 'Luanda'),
('Cliente Geral', 'CLIENTE', '925000000', 'cliente@email.com', 'Luanda');

INSERT INTO produtos (codigo, nome, categoria, unidade_medida, quantidade_stock, stock_minimo, preco_unitario) VALUES
('PRD001', 'Papel A4', 'Material de Escritório', 'UN', 50, 10, 2500),
('PRD002', 'Tinteiro HP', 'Informática', 'UN', 20, 5, 15000),
('PRD003', 'Caneta Azul', 'Material de Escritório', 'UN', 100, 20, 150);
