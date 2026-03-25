CREATE DATABASE gerenciamento_de_pedidos;

CREATE TABLE Pedido{
	n°_pedido INT PRIMARY KEY,
	data_pedido DATE NOT NULL,
	nome_cliente VARCHAR(170) NOT NULL,
	endereco_entrega VARCHAR(200) NOT NULL,
	situacao_de_entrega VARCHAR(20) NOT NULL,
	descricao VARCHAR(500) NOT NULL 
};
SHOW TABLES;