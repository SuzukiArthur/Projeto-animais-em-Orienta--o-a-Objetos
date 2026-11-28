CREATE DATABASE IF NOT EXISTS animais CHARACTER SET utf8mb4;
USE animais;

CREATE TABLE IF NOT EXISTS tutor (
    id       INT AUTO_INCREMENT PRIMARY KEY,
    nome     VARCHAR(100) NOT NULL,
    telefone VARCHAR(30)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS animal (
    id               INT AUTO_INCREMENT PRIMARY KEY,
    tutor_id         INT          NOT NULL,
    tipo             VARCHAR(20)  NOT NULL,
    nome             VARCHAR(100) NOT NULL,
    especie          VARCHAR(100) NOT NULL,
    idade            INT          NOT NULL,
    peso             DOUBLE       NOT NULL,
    numero_patas     INT,
    producao_leite   DOUBLE,
    envergadura_asas DOUBLE,
    capacidade_voo   TINYINT(1),
    CONSTRAINT fk_animal_tutor FOREIGN KEY (tutor_id) REFERENCES tutor(id) ON DELETE CASCADE
) ENGINE=InnoDB;CREATE TABLE IF NOT EXISTS animal (     id               INT AUTO_INCREMENT PRIMARY KEY,     tutor_id         INT          NOT NULL,     tipo             VARCHAR(20)  NOT NULL,     nome             VARCHAR(100) NOT NULL,     especie          VARCHAR(100) NOT NULL,     idade            INT          NOT NULL,     peso             DOUBLE       NOT NULL,     numero_patas     INT,     producao_leite   DOUBLE,     envergadura_asas DOUBLE,     capacidade_voo   TINYINT(1),     CONSTRAINT fk_animal_tutor FOREIGN KEY (tutor_id) REFERENCES tutor(id) ON DELETE CASCADE ) ENGINE=InnoDB
