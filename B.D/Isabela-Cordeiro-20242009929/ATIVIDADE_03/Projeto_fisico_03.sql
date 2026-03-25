CREATE DATABASE controle_de_empréstimos_em_uma_biblioteca;

CREATE TABLE Empréstimo{
	id_emprestimo INT PRIMARY KEY,
	ISBN CHAR(13) NOT NULL,
	titulo VARCHAR(150) NOT NULL,
	nome_do_autor VARCHAR(170) NOT NULL,
	data_emprestimo DATE NOT NULL,
	data_devolucao DATE NOT NULL,
	nome_do_leitor VARCHAR(170) NOT NULL,
	email VARCHAR(170),
	telefone CHAR(11)
};
SHOW TABLES;