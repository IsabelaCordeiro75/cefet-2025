CREATE TABLE Empréstima_livro (
   ISBN CHAR(13) PRIMARY KEY AUTO_INCREMENT,
   título VARCHAR(150) NOT NULL
);

CREATE TABLE Autor (
   ISBN_livro CHAR(13),
   autor_nome VARCHAR(100),
   país_nascimento VARCHAR(50),
   PRIMARY KEY (isbn_livro, nome, pais_nascimento),
   FOREIGN KEY (isbn_livro) REFERENCES livros(isbn)
);