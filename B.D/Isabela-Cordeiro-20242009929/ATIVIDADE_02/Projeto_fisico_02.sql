CREATE DATABASE produtos_em_estoque;

CREATE TABLE Produto (
   codigo_unico CHAR(12) PRIMARY KEY,
   nome VARCHAR(150) NOT NULL,
   descricao VARCHAR(500) NOT NULL,
	quantidade INT NOT NULL,
	preco_unitario FLOAT NOT NULL
);

SHOW TABLES;
