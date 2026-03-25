SHOW databases;
CREATE DATABASE funcionarios_tabela;
USE funcionarios_tabela;

CREATE TABLE funcionarios(
id INT PRIMARY KEY AUTO_INCREMENT,
nome VARCHAR(32) NOT NULL,
departamento VARCHAR(32),
salario FLOAT NOT NULL
);
SHOW TABLES;

INSERT INTO funcionarios(id,nome,departamento,salario)
VALUES
("1","João","TI",5300.00),
("2","Ana","RH",5500.72),
("3","Pedro","Finanças",6050.91),
("4","Maria","TI",6970.42),
("5","Clara","Null",4100.50);

SELECT*FROM funcionarios;

SELECT nome,salario FROM funcionarios;

SELECT*FROM funcionarios WHERE salario>=5500;

SELECT nome,salario FROM funcionarios WHERE salario>=5500;

SELECT AVG(salario), SUM(salario) FROM funcionarios;
SELECT AVG(salario) AS media FROM funcionarios;

SELECT COUNT(*) FROM funcionarios;

SELECT COUNT(salario) FROM funcionarios;

SELECT COUNT(departamento) FROM funcionarios;