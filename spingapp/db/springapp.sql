CREATE DATABASE IF NOT EXISTS springapp CHARACTER SET utf8mb4;

USE springapp;

CREATE TABLE IF NOT EXISTS products (
  id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
  description VARCHAR(255),
  price DOUBLE
);
CREATE INDEX products_description ON products(description);
