CREATE DATABASE Isabela_Cordeiro_agenda;
USE Isabela_Cordeiro_agenda;

SELECT distinct nome from contato, contato_telefone WHERE contato_id = id;
SELECT nome, CONCAT ( endereco_logradouro, endereco_numero, endereco_complemento, endereco_cep, endereco_cidade) AS endereco FROM contato WHERE endereco_logradouro IS NOT NULL;
SELECT nome, COUNT(telefone) AS quantidade_telefones FROM contato, contato_telefone WHERE id = contato_id GROUP BY nome ORDER BY nome ASC;
SELECT nome, GROUP_CONCAT(telefone) AS telefones FROM contato, contato_telefone WHERE contato_id = id GROUP BY id;
SELECT nome, CONCAT ( endereco_logradouro, endereco_numero, endereco_complemento, endereco_cep, endereco_cidade) AS endereco FROM contato WHERE endereco_cidade= "São Paulo";
SELECT endereco_cidade, COUNT(id) AS num_contato FROM contato GROUP BY endereco_cidade ORDER BY endereco_cidade ASC;