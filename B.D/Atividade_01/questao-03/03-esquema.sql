CREATE TABLE árvore (
   id INT PRIMARY KEY AUTO_INCREMENT,
   espécie VARCHAR(100) NOT NULL,
   data_plantio DATE,
   localizacao_latitude FLOAT NOT NULL,
   localizacao_longitude FLOAT NOT NULL,
   nome_projeto VARCHAR(100)
);

CREATE TABLE Registro (
   id_arvore INT,
   altura FLOAT,
   data DATE,
   PRIMARY KEY (id_arvore, altura, data),
   FOREIGN KEY (id_arvore) REFERENCES árvore(id)
);