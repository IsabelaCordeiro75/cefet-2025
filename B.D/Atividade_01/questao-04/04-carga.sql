INSERT INTO Pedido (id, data, nome_cliente, endereço_entrega, situação) VALUES
(1, '2024-06-01', 'João Silva', 'Rua das Flores, 123', 'Em andamento'),
(2, '2024-06-02', 'Maria Souza', 'Avenida Central, 456', 'Entregue');

INSERT INTO Itens (id_pedido, item) VALUES
(1, 'Notebook'),
(1, 'Mouse'),
(2, 'Teclado'),
(2, 'Monitor');