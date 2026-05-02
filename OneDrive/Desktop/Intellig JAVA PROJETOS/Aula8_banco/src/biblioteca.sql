CREATE DATABASE biblioteca;

CREATE TABLE livro (
    id SERIAL PRIMARY KEY,
    titulo VARCHAR(120) NOT NULL,
    autor VARCHAR(100) NOT NULL,
    ano_publicacao INTEGER NOT NULL,
    disponivel BOOLEAN NOT NULL DEFAULT TRUE,
    data_cadastro TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX idx_livro_titulo ON livro(titulo);
CREATE INDEX idx_livro_autor ON livro(autor);

INSERT INTO livro (titulo, autor, ano_publicacao, disponivel) VALUES
    ('Clean Code', 'Robert C. Martin', 2008, true),
    ('Design Patterns', 'Gang of Four', 1994, true),
    ('The Pragmatic Programmer', 'Hunt & Thomas', 1999, false),
    ('Refactoring', 'Martin Fowler', 2018, true),
    ('Java Efetivo', 'Joshua Bloch', 2017, true);

SELECT * FROM livro;
