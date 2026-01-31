CREATE DATABASE inventorydb;
USE inventorydb;
CREATE TABLE inventory (
    id INT AUTO_INCREMENT PRIMARY KEY,
    product_name VARCHAR(100) NOT NULL,
    category VARCHAR(50) NOT NULL,
    price DECIMAL(10,2) NOT NULL
);
INSERT INTO inventory (product_name, category, price) VALUES
('Dell Laptop', 'Electronics', 55000),
('HP Laptop', 'Electronics', 48000),
('Lenovo ThinkPad', 'Electronics', 62000),
('Office Chair', 'Furniture', 7000),
('Wooden Table', 'Furniture', 12000),
('Sofa Set', 'Furniture', 35000),
('iPhone 13', 'Electronics', 65000),
('Samsung Galaxy S22', 'Electronics', 52000),
('Notebook', 'Stationery', 80),
('Pen Pack', 'Stationery', 120),
('Printer', 'Electronics', 15000),
('Desk Lamp', 'Furniture', 1800);

