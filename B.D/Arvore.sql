cadastro_alunosUSE isabela_agenda;
CREATE TABLE arvore (
	id INT PRIMARY KEY AUTO_INCREMENT,
	especie VARCHAR(40) NOT NULL,
	localização_latitude VARCHAR(30) NOT NULL,
	localização_longitude VARCHAR(30) NOT NULL 
	);
	
CREATE TABLE arvore_altura (
	arvore_id INT,
	data VARCHAR (15),
	valor FLOAT (20),
	PRIMARY KEY (arvore_id, data, valor),
	FOREIGN KEY (arvore_id)	REFERENCES arvore(id)
	);
	
	SHOW TABLES;