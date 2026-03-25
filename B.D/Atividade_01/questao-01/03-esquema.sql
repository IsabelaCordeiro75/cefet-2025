CREATE TABLE aluno (
   matricula INT PRIMARY KEY AUTO_INCREMENT,
   curso VARCHAR(100) NOT NULL,
	nome VARCHAR(100) NOT NULL,
   data_nascimento DATE NOT NULL,
   CPF CHAR(11) NOT NULL UNIQUE,
   e-mail VARCHAR(100) NOT NULL,
   endereco_cidade VARCHAR(50) NOT NULL,
   endereco_logradouro VARCHAR(100) NOT NULL,
   endereco_numero VARCHAR(10) NOT NULL,
   endereco_complemento VARCHAR(50)
);

CREATE TABLE Aluno_Telefones (
   aluno_matricula INT,
   telefone VARCHAR(15),
   PRIMARY KEY (aluno_matricula, telefone),
   FOREIGN KEY (aluno_matricula) REFERENCES aluno(matricula)
);