-- Создание и заполнение базы данных "Библиотека"
-- Запуск:  psql -U postgres -f sql/create_db.sql
-- (если база library уже есть, сначала удалите её: DROP DATABASE library;)

CREATE DATABASE library;
\c library

-- Сущность 1: авторы
CREATE TABLE authors (
    id      SERIAL PRIMARY KEY,
    name    VARCHAR(100) NOT NULL,
    country VARCHAR(50)
);

-- Сущность 2: книги (связь многие-к-одному с авторами)
CREATE TABLE books (
    id        SERIAL PRIMARY KEY,
    title     VARCHAR(200) NOT NULL,
    year      INTEGER,
    author_id INTEGER NOT NULL REFERENCES authors(id) ON DELETE CASCADE
);

INSERT INTO authors (name, country) VALUES
    ('Лев Толстой', 'Россия'),
    ('Фёдор Достоевский', 'Россия'),
    ('Антон Чехов', 'Россия');

INSERT INTO books (title, year, author_id) VALUES
    ('Война и мир', 1869, 1),
    ('Анна Каренина', 1877, 1),
    ('Преступление и наказание', 1866, 2),
    ('Идиот', 1869, 2),
    ('Вишнёвый сад', 1904, 3);
