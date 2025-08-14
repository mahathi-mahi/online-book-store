CREATE DATABASE IF NOT EXISTS bookstore_db;
USE bookstore_db;
CREATE TABLE IF NOT EXISTS books (
  id INT PRIMARY KEY AUTO_INCREMENT,
  title VARCHAR(150) NOT NULL,
  author VARCHAR(100) NOT NULL,
  price DECIMAL(10,2) NOT NULL
);
INSERT INTO books(title, author, price) VALUES
  ('Clean Code', 'Robert C. Martin', 450.00),
  ('Effective Java', 'Joshua Bloch', 550.00),
  ('Design Patterns', 'GoF', 600.00);
