SHOW databases;
CREATE database cordeiro; 

CREATE TABLE contato(
id INT PRIMARY KEY AUTO_INCREMENT,
nome VARCHAR(64) not NULL,
telefone CHAR(11),
email VARCHAR(128),
endereco VARCHAR(256)
);
SHOW TABLES;
USE cordeiro;

INSERT INTO contato(nome,telefone,email,endereco)
VALUES
("Isabela","31123","isabela@email","Rua X,42"),
("Eduarda","37010","null","null"),
("Heitor","37000","heitor@email","null"),
("Diedo","null","null","R.Z,0");

SELECT*FROM contato;
SELECT nome,endereco, email,telefone FROM contato WHERE nome="isabela";

SELECT nome,telefone
FROM contato
ORDER BY nome DESC;

SELECT*
FROM contato
WHERE telefone IS NULL;

SELECT*
FROM contato
WHERE telefone IS NOT NULL;

SELECT nome, telefone,email
FROM contato
WHERE nome LIKE "%e%";