DROP TABLE IF EXISTS Aluno;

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

CREATE TABLE Veículo{
	placa CHAR(7) UNIQUE PRIMARY KEY,
	categoria VARCHAR(20) NOT NULL,
	data_hora_entrada DATETIME NOT NULL,
	data_hora_saida DATETIME NOT NULL,
	tarifa_por_15min DATETIME NOT NULL,
	tipo_pagamento VARCHAR(15) NOT NULL 
};

CREATE TABLE Pedido{
	n°_pedido INT PRIMARY KEY,
	data_pedido DATE NOT NULL,
	nome_cliente VARCHAR(170) NOT NULL,
	endereco_entrega VARCHAR(200) NOT NULL,
	situacao_de_entrega VARCHAR(20) NOT NULL,
	descricao VARCHAR(500) NOT NULL 
};
