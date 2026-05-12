DROP DATABASE IF EXISTS bookcatalog;

CREATE DATABASE bookcatalog;

\c bookcatalog;

CREATE TABLE book (
    id BIGSERIAL PRIMARY KEY,
    title VARCHAR(255),
    author VARCHAR(255),
    year_publication INT,
    category VARCHAR(100)
);

INSERT INTO book (title, author, year_publication, category)
VALUES (
        'Dom Casmurro',
        'Machado de Assis',
        1899,
        'Romance'
    ),
    (
        'Grande Sertão: Veredas',
        'João Guimarães Rosa',
        1956,
        'Romance'
    ),
    (
        'Vidas Secas',
        'Graciliano Ramos',
        1938,
        'Romance'
    ),
    (
        'O Cortiço',
        'Aluísio Azevedo',
        1890,
        'Naturalismo'
    ),
    (
        'Memórias Póstumas de Brás Cubas',
        'Machado de Assis',
        1881,
        'Romance'
    ),
    (
        'A Hora da Estrela',
        'Clarice Lispector',
        1977,
        'Romance'
    ),
    (
        'Quincas Borba',
        'Machado de Assis',
        1891,
        'Romance'
    ),
    (
        'O Guarani',
        'José de Alencar',
        1857,
        'Romantismo'
    ),
    (
        'Iracema',
        'José de Alencar',
        1865,
        'Romantismo'
    ),
    (
        'Sagarana',
        'João Guimarães Rosa',
        1946,
        'Conto'
    ),
    (
        'O Programador Pragmático',
        'Andrew Hunt',
        1999,
        'Tecnologia'
    ),
    (
        'Clean Architecture',
        'Robert C. Martin',
        2017,
        'Tecnologia'
    ),
    (
        'Dune',
        'Frank Herbert',
        1965,
        'Ficção Científica'
    ),
    (
        '1984',
        'George Orwell',
        1949,
        'Ficção'
    );