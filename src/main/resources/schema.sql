-- Script SQL para inicializar la base de datos
-- Este script se ejecuta automáticamente si es necesario

CREATE DATABASE IF NOT EXISTS springboot_demo;
USE springboot_demo;

-- Tabla categorias
CREATE TABLE IF NOT EXISTS categorias (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL UNIQUE,
    descripcion VARCHAR(500),
    presupuesto DOUBLE NOT NULL,
    cantidad_productos INT DEFAULT 0,
    fecha_creacion DATETIME NOT NULL,
    INDEX idx_nombre (nombre),
    INDEX idx_presupuesto (presupuesto)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Tabla productos
CREATE TABLE IF NOT EXISTS productos (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(150) NOT NULL,
    precio DOUBLE NOT NULL,
    stock INT NOT NULL,
    fecha_creacion DATETIME NOT NULL,
    categoria_id BIGINT NOT NULL,
    FOREIGN KEY (categoria_id) REFERENCES categorias(id) ON DELETE CASCADE,
    INDEX idx_nombre (nombre),
    INDEX idx_precio (precio),
    INDEX idx_categoria (categoria_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Datos de ejemplo
INSERT INTO categorias (nombre, descripcion, presupuesto, cantidad_productos, fecha_creacion) VALUES
('Electrónica', 'Productos electrónicos y tecnología', 50000.00, 0, NOW()),
('Ropa', 'Ropa y accesorios de moda', 30000.00, 0, NOW()),
('Hogar', 'Artículos para el hogar', 25000.00, 0, NOW()),
('Deportes', 'Equipamiento deportivo', 20000.00, 0, NOW());

INSERT INTO productos (nombre, precio, stock, fecha_creacion, categoria_id) VALUES
('Laptop HP', 1500.99, 25, NOW(), 1),
('Mouse Logitech', 29.99, 100, NOW(), 1),
('Teclado Mecánico', 89.99, 50, NOW(), 1),
('Camiseta Nike', 45.50, 200, NOW(), 2),
('Pantalón Jeans', 65.00, 150, NOW(), 2),
('Lámpara LED', 35.99, 80, NOW(), 3),
('Almohada Memory Foam', 55.00, 60, NOW(), 3),
('Balón de Fútbol', 25.99, 120, NOW(), 4),
('Raqueta de Tenis', 120.00, 30, NOW(), 4);
