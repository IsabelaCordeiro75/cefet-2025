cadastro_alunosUSE isabela_agenda;
	
CREATE TABLE Contatos(
	id INT PRIMARY KEY AUTO_INCREMENT,
	nome VARCHAR(60) NOT NULL
);
	
CREATE TABLE Telefones(
	contato_id INT,
	telefone CHAR(11),
	PRIMARY KEY (contato_id, telefone),
	FOREIGN KEY (contato_id) REFERENCES Contatos(id)
);

INSERT INTO Contatos VALUES
(1, "Ana"),
(2, "João"),
(3, "Maria")
;

INSERT  INTO Telefones VALUES
(1, "37123"),
(1, "37999"),
(3, "37123")
;

INSERT  INTO Telefones VALUES
(7, "31111")
;

SHOW TABLES;

SELECT*FROM contatos;

SELECT*FROM telefones;

SELECT*FROM Contatos, Telefones WHERE id = contato_id;

SELECT telefone FROM Contatos, Telefones WHERE id=contato_id AND nome = "Ana";