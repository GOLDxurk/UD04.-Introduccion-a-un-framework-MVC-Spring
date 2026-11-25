-- H2 ejecuta este script en cada conexion nueva, asi que es idempotente
CREATE TABLE IF NOT EXISTS products (
  id INT AUTO_INCREMENT PRIMARY KEY,
  description VARCHAR(255),
  price DOUBLE
);
MERGE INTO products (id, description, price) KEY(id) VALUES (1, 'Lamp', 5.75);
MERGE INTO products (id, description, price) KEY(id) VALUES (2, 'Table', 75.25);
MERGE INTO products (id, description, price) KEY(id) VALUES (3, 'Chair', 22.79);
