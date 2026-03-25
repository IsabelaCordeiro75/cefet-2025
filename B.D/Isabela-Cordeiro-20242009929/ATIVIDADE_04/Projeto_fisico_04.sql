CREATE DATABASE controle_de_veículos_em_um_estacionamento;

CREATE TABLE Veículo{
	placa CHAR(7) UNIQUE PRIMARY KEY,
	categoria VARCHAR(20) NOT NULL,
	data_hora_entrada DATETIME NOT NULL,
	data_hora_saida DATETIME NOT NULL,
	tarifa_por_15min DATETIME NOT NULL,
	tipo_pagamento VARCHAR(15) NOT NULL 
};
SHOW DATABASES;