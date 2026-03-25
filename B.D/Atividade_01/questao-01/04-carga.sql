INSER INTO aluno (curso, nome, data_nascimento, CPF, e-mail, endereco_cidade, endereco_logradouro, endereco_numero, endereco_complemento)
VALUES
('Engenharia','Ana Silva', '2000-05-15', '12345678901', 'ana.silva@email.com', 'São Paulo', 'Rua das Flores', '123', 'Apto 101'),
('Medicina', 'Bruno Souza', '1999-08-22', '10987654321', 'bruno.souza@email.com', 'Rio de Janeiro', 'Av. Central', '456', NULL);

INSERT INTO Aluno_Telefones (aluno_matricula, telefone)
VALUES
(0, '(11)91234-5678'),
(1, '(21)99876-5432');