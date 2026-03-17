-- ========================================
-- SCRIPT SQL COMPLETO - SPRINGBOOT DEMO
-- Base de datos: springboot_demo
-- ========================================

-- Eliminar base de datos si existe (opcional)
-- DROP DATABASE IF EXISTS springboot_demo;

-- Crear base de datos
CREATE DATABASE IF NOT EXISTS springboot_demo
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE springboot_demo;

-- ========================================
-- TABLA: categorias
-- Almacena las categorías de productos
-- ========================================
CREATE TABLE IF NOT EXISTS categorias (
    id BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT 'ID único de la categoría',
    nombre VARCHAR(100) NOT NULL UNIQUE COMMENT 'Nombre de la categoría',
    descripcion VARCHAR(500) COMMENT 'Descripción de la categoría',
    presupuesto DOUBLE NOT NULL COMMENT 'Presupuesto asignado a la categoría',
    cantidad_productos INT DEFAULT 0 COMMENT 'Cantidad de productos en la categoría',
    fecha_creacion DATETIME NOT NULL COMMENT 'Fecha de creación de la categoría',
    
    -- Índices para optimizar consultas
    INDEX idx_nombre (nombre),
    INDEX idx_presupuesto (presupuesto),
    INDEX idx_fecha_creacion (fecha_creacion)
) ENGINE=InnoDB 
  DEFAULT CHARSET=utf8mb4 
  COLLATE=utf8mb4_unicode_ci
  COMMENT='Tabla de categorías de productos';

-- ========================================
-- TABLA: productos
-- Almacena los productos del sistema
-- ========================================
CREATE TABLE IF NOT EXISTS productos (
    id BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT 'ID único del producto',
    nombre VARCHAR(150) NOT NULL COMMENT 'Nombre del producto',
    precio DOUBLE NOT NULL COMMENT 'Precio del producto',
    stock INT NOT NULL COMMENT 'Stock disponible',
    fecha_creacion DATETIME NOT NULL COMMENT 'Fecha de creación del producto',
    categoria_id BIGINT NOT NULL COMMENT 'ID de la categoría a la que pertenece',
    
    -- Clave foránea
    CONSTRAINT fk_producto_categoria 
        FOREIGN KEY (categoria_id) 
        REFERENCES categorias(id) 
        ON DELETE CASCADE 
        ON UPDATE CASCADE,
    
    -- Índices para optimizar consultas
    INDEX idx_nombre (nombre),
    INDEX idx_precio (precio),
    INDEX idx_stock (stock),
    INDEX idx_categoria (categoria_id),
    INDEX idx_fecha_creacion (fecha_creacion)
) ENGINE=InnoDB 
  DEFAULT CHARSET=utf8mb4 
  COLLATE=utf8mb4_unicode_ci
  COMMENT='Tabla de productos';

-- ========================================
-- DATOS DE EJEMPLO
-- ========================================

-- Insertar categorías
INSERT INTO categorias (nombre, descripcion, presupuesto, cantidad_productos, fecha_creacion) VALUES
('Electrónica', 'Productos electrónicos y tecnología de última generación', 50000.00, 0, '2025-12-23 10:00:00'),
('Ropa', 'Ropa y accesorios de moda para todas las edades', 30000.00, 0, '2025-12-23 10:00:00'),
('Hogar', 'Artículos y muebles para el hogar', 25000.00, 0, '2025-12-23 10:00:00'),
('Deportes', 'Equipamiento y accesorios deportivos', 20000.00, 0, '2025-12-23 10:00:00'),
('Libros', 'Libros de diversos géneros y categorías', 15000.00, 0, '2025-12-23 10:00:00');

-- Insertar productos de Electrónica
INSERT INTO productos (nombre, precio, stock, fecha_creacion, categoria_id) VALUES
('Laptop HP Pavilion 15', 1500.99, 25, '2025-12-23 10:30:00', 1),
('Mouse Logitech MX Master 3', 99.99, 100, '2025-12-23 10:30:00', 1),
('Teclado Mecánico Corsair K95', 189.99, 50, '2025-12-23 10:30:00', 1),
('Monitor Samsung 27" 4K', 399.99, 30, '2025-12-23 10:30:00', 1),
('Auriculares Sony WH-1000XM4', 349.99, 45, '2025-12-23 10:30:00', 1),
('Tablet iPad Air', 599.99, 20, '2025-12-23 10:30:00', 1),
('Smartphone Samsung Galaxy S23', 899.99, 35, '2025-12-23 10:30:00', 1);

-- Insertar productos de Ropa
INSERT INTO productos (nombre, precio, stock, fecha_creacion, categoria_id) VALUES
('Camiseta Nike Dri-FIT', 45.50, 200, '2025-12-23 11:00:00', 2),
('Pantalón Jeans Levi\'s 501', 89.99, 150, '2025-12-23 11:00:00', 2),
('Zapatillas Adidas Ultraboost', 180.00, 80, '2025-12-23 11:00:00', 2),
('Chaqueta North Face', 250.00, 60, '2025-12-23 11:00:00', 2),
('Sudadera Puma', 65.00, 120, '2025-12-23 11:00:00', 2);

-- Insertar productos de Hogar
INSERT INTO productos (nombre, precio, stock, fecha_creacion, categoria_id) VALUES
('Lámpara LED Philips', 35.99, 80, '2025-12-23 11:30:00', 3),
('Almohada Memory Foam', 55.00, 60, '2025-12-23 11:30:00', 3),
('Juego de Sábanas Queen', 79.99, 70, '2025-12-23 11:30:00', 3),
('Aspiradora Roomba', 499.99, 25, '2025-12-23 11:30:00', 3),
('Cafetera Nespresso', 199.99, 40, '2025-12-23 11:30:00', 3);

-- Insertar productos de Deportes
INSERT INTO productos (nombre, precio, stock, fecha_creacion, categoria_id) VALUES
('Balón de Fútbol Adidas', 25.99, 120, '2025-12-23 12:00:00', 4),
('Raqueta de Tenis Wilson', 120.00, 30, '2025-12-23 12:00:00', 4),
('Bicicleta de Montaña Trek', 899.99, 15, '2025-12-23 12:00:00', 4),
('Pesas Ajustables 20kg', 149.99, 50, '2025-12-23 12:00:00', 4),
('Cuerda para Saltar', 12.99, 200, '2025-12-23 12:00:00', 4);

-- Insertar productos de Libros
INSERT INTO productos (nombre, precio, stock, fecha_creacion, categoria_id) VALUES
('Clean Code - Robert Martin', 45.99, 100, '2025-12-23 12:30:00', 5),
('El Principito', 15.99, 150, '2025-12-23 12:30:00', 5),
('1984 - George Orwell', 18.99, 120, '2025-12-23 12:30:00', 5),
('Cien Años de Soledad', 22.99, 90, '2025-12-23 12:30:00', 5);

-- Actualizar cantidad de productos en categorías
UPDATE categorias SET cantidad_productos = (
    SELECT COUNT(*) FROM productos WHERE categoria_id = categorias.id
);

-- ========================================
-- CONSULTAS DE VERIFICACIÓN
-- ========================================

-- Ver todas las categorías con su cantidad de productos
SELECT 
    c.id,
    c.nombre,
    c.descripcion,
    c.presupuesto,
    c.cantidad_productos,
    c.fecha_creacion
FROM categorias c
ORDER BY c.presupuesto DESC;

-- Ver todos los productos con su categoría
SELECT 
    p.id,
    p.nombre AS producto,
    p.precio,
    p.stock,
    c.nombre AS categoria,
    p.fecha_creacion
FROM productos p
INNER JOIN categorias c ON p.categoria_id = c.id
ORDER BY p.precio DESC;

-- Ver productos por categoría
SELECT 
    c.nombre AS categoria,
    COUNT(p.id) AS total_productos,
    SUM(p.stock) AS stock_total,
    AVG(p.precio) AS precio_promedio,
    SUM(p.precio * p.stock) AS valor_inventario
FROM categorias c
LEFT JOIN productos p ON c.id = p.categoria_id
GROUP BY c.id, c.nombre
ORDER BY total_productos DESC;

-- Ver productos con precio mayor a $100
SELECT * FROM productos WHERE precio > 100.00 ORDER BY precio DESC;

-- Ver productos con stock bajo (menos de 50 unidades)
SELECT * FROM productos WHERE stock < 50 ORDER BY stock ASC;

-- ========================================
-- FIN DEL SCRIPT
-- ========================================
