
CREATE DATABASE IF NOT EXISTS helpdesk_jpql;
USE helpdesk_jpql;

CREATE TABLE usuario (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(120) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE,
    senha VARCHAR(255) NOT NULL
);

CREATE TABLE tecnico (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(120) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE
);

CREATE TABLE categoria (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL UNIQUE,
    descricao VARCHAR(255)
);

CREATE TABLE equipamento (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(120) NOT NULL,
    numero_serie VARCHAR(100) NOT NULL UNIQUE,
    descricao VARCHAR(255)
);

CREATE TABLE chamado (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    titulo VARCHAR(150) NOT NULL,
    descricao TEXT NOT NULL,
    prioridade VARCHAR(20) NOT NULL,
    status VARCHAR(30) NOT NULL,
    data_criacao DATETIME NOT NULL,
    data_atualizacao DATETIME,

    usuario_id BIGINT NOT NULL,
    tecnico_id BIGINT,
    categoria_id BIGINT NOT NULL,
    equipamento_id BIGINT,

    CONSTRAINT fk_chamado_usuario
        FOREIGN KEY (usuario_id)
        REFERENCES usuario(id),

    CONSTRAINT fk_chamado_tecnico
        FOREIGN KEY (tecnico_id)
        REFERENCES tecnico(id),

    CONSTRAINT fk_chamado_categoria
        FOREIGN KEY (categoria_id)
        REFERENCES categoria(id),

    CONSTRAINT fk_chamado_equipamento
        FOREIGN KEY (equipamento_id)
        REFERENCES equipamento(id)
);

