CREATE DATABASE cadastro_alunos;

CREATE TABLE Aluno (
    matricula CHAR(12) PRIMARY KEY,
    nome_completo VARCHAR(150) NOT NULL,
    data_de_nascimento DATE NOT NULL,
    cpf CHAR(11) UNIQUE NOT NULL,
    telefone CHAR(11),
    email VARCHAR(150),
    endereco VARCHAR(150),
    curso VARCHAR(70) NOT NULL
);
SHOW TABLES;