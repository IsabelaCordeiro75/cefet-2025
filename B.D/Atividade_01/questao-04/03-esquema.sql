CREATE TABLE Pedido (
   id INT PRIMARY KEY,
   data DATE NOT NULL,
   nome_cliente VARCHAR(100) NOT NULL,
   endereco_entrega VARCHAR(150) NOT NULL,
   situação VARCHAR(50) NOT NULL
);

CREATE TABLE Itens (
   id_pedido INT,
   item VARCHAR(100),
   PRIMARY KEY (id_pedido, item),
   FOREIGN KEY (id_pedido) REFERENCES Pedido(id)
);