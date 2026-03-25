SHOW DATABASES;
CREATE database isabela_agenda;
CREATE TABLE contato(
id INT PRIMARY KEY AUTO_INCREMENT,
nome VARCHAR(64) vot NULL,
telefone CHAR(11),
email VARCHAR(128),
endereco VARCHAR(256)
);
USE isabela_agenda;

SELECT*FROM contato;

INSERT INTO contato(nome,telefone,email)
VALUES
('André','319999999','andre@email');

SELECT nome,telefone
FROM contato
WHERE id>3;

SELECT *
FROM contato
WHERE id>=3 AND id<=6;
id BETWEEN 3 AND 6;

SELECT *
FROM contato
WHERE id!=4;

SELECT nome,email FROM contato;

SELECT*
FROM contato
WHERE nome= 'andre';

SELECT*
FROM contato
WHERE nome LIKE'A%';

SELECT*
FROM contato
WHERE nome LIKE'%n%';

SELECT*
FROM contato
WHERE telefone LIKE '37%';

SELECT*
FROM contato
WHERE telefone LIKE '__9%';

SELECT*
FROM contato
WHERE telefone not LIKE '__9%';

