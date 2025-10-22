DROP TABLE IF EXISTS product;

CREATE TABLE product (
   id SERIAL PRIMARY KEY,
   name VARCHAR(255) NOT NULL,
   description TEXT,
   price DECIMAL(10, 2) NOT NULL,
   in_stock BOOLEAN NOT NULL
);
