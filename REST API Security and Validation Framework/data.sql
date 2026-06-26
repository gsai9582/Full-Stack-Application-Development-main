-- Sample SQL Data for restapi_db

CREATE DATABASE IF NOT EXISTS restapi_db;
USE restapi_db;

-- The table will be created automatically by Hibernate, 
-- but here is the manual creation script for reference:
-- CREATE TABLE products (
--     id BIGINT AUTO_INCREMENT PRIMARY KEY,
--     name VARCHAR(100) NOT NULL,
--     description TEXT NOT NULL,
--     price DOUBLE NOT NULL,
--     category VARCHAR(255) NOT NULL,
--     stock_quantity INT NOT NULL
-- );

INSERT INTO products (name, description, price, category, stock_quantity) VALUES 
('Laptop', 'High performance gaming laptop', 1200.00, 'Electronics', 15),
('Smartphone', 'Latest model with AMOLED display', 800.00, 'Electronics', 25),
('Office Chair', 'Ergonomic leather chair', 150.00, 'Furniture', 10),
('Coffee Maker', 'Automatic espresso machine', 200.00, 'Appliances', 5);
