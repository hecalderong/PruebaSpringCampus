-- ========================================
-- CONSULTAS PERSONALIZADAS
-- Ejemplos de uso de las consultas del sistema
-- ========================================

USE springboot_demo;

-- ========================================
-- CONSULTAS SOBRE CATEGORÍAS
-- ========================================

-- 1. Buscar categoría por nombre (Query personalizada 1)
SELECT * FROM categorias WHERE nombre = 'Electrónica';

-- 2. Buscar categorías con presupuesto mayor a un valor (Query personalizada 2)
SELECT * FROM categorias WHERE presupuesto > 20000.00 ORDER BY presupuesto DESC;

-- 3. Categorías ordenadas por cantidad de productos
SELECT * FROM categorias ORDER BY cantidad_productos DESC;

-- 4. Categorías con más de 3 productos
SELECT c.*, COUNT(p.id) as total_productos
FROM categorias c
LEFT JOIN productos p ON c.id = p.categoria_id
GROUP BY c.id
HAVING total_productos > 3;

-- ========================================
-- CONSULTAS SOBRE PRODUCTOS
-- ========================================

-- 5. Buscar producto por nombre (Query personalizada 1)
SELECT * FROM productos WHERE nombre = 'Laptop HP Pavilion 15';

-- 6. Buscar productos en un rango de precio (Query personalizada 2)
SELECT * FROM productos 
WHERE precio BETWEEN 50.00 AND 200.00 
ORDER BY precio ASC;

-- 7. Buscar productos por categoría
SELECT p.*, c.nombre as categoria
FROM productos p
INNER JOIN categorias c ON p.categoria_id = c.id
WHERE c.id = 1;

-- 8. Buscar productos con stock bajo (menos de 50)
SELECT * FROM productos 
WHERE stock < 50 
ORDER BY stock ASC;

-- 9. Buscar productos que contengan un texto en el nombre
SELECT * FROM productos 
WHERE nombre LIKE '%Nike%'
ORDER BY nombre;

-- ========================================
-- CONSULTAS ESTADÍSTICAS
-- ========================================

-- 10. Productos más caros por categoría
SELECT 
    c.nombre AS categoria,
    p.nombre AS producto,
    p.precio,
    p.stock
FROM productos p
INNER JOIN categorias c ON p.categoria_id = c.id
WHERE p.precio = (
    SELECT MAX(precio) 
    FROM productos 
    WHERE categoria_id = c.id
)
ORDER BY p.precio DESC;

-- 11. Valor total del inventario por categoría
SELECT 
    c.nombre AS categoria,
    COUNT(p.id) AS total_productos,
    SUM(p.stock) AS stock_total,
    ROUND(AVG(p.precio), 2) AS precio_promedio,
    ROUND(SUM(p.precio * p.stock), 2) AS valor_inventario
FROM categorias c
LEFT JOIN productos p ON c.id = p.categoria_id
GROUP BY c.id, c.nombre
ORDER BY valor_inventario DESC;

-- 12. Top 10 productos más caros
SELECT 
    p.nombre,
    p.precio,
    p.stock,
    c.nombre AS categoria
FROM productos p
INNER JOIN categorias c ON p.categoria_id = c.id
ORDER BY p.precio DESC
LIMIT 10;

-- 13. Productos creados en el último mes
SELECT 
    p.nombre,
    p.precio,
    c.nombre AS categoria,
    p.fecha_creacion
FROM productos p
INNER JOIN categorias c ON p.categoria_id = c.id
WHERE p.fecha_creacion >= DATE_SUB(NOW(), INTERVAL 1 MONTH)
ORDER BY p.fecha_creacion DESC;

-- 14. Categorías sin productos
SELECT c.*
FROM categorias c
LEFT JOIN productos p ON c.id = p.categoria_id
WHERE p.id IS NULL;

-- 15. Productos con stock crítico (menos de 20)
SELECT 
    p.nombre,
    p.stock,
    c.nombre AS categoria,
    CASE 
        WHEN p.stock = 0 THEN 'SIN STOCK'
        WHEN p.stock < 10 THEN 'CRÍTICO'
        WHEN p.stock < 20 THEN 'BAJO'
        ELSE 'NORMAL'
    END AS estado_stock
FROM productos p
INNER JOIN categorias c ON p.categoria_id = c.id
WHERE p.stock < 20
ORDER BY p.stock ASC;

-- ========================================
-- CONSULTAS DE ACTUALIZACIÓN
-- ========================================

-- 16. Actualizar presupuesto de una categoría
UPDATE categorias 
SET presupuesto = 60000.00 
WHERE nombre = 'Electrónica';

-- 17. Incrementar precio de productos de una categoría en un 10%
UPDATE productos p
INNER JOIN categorias c ON p.categoria_id = c.id
SET p.precio = p.precio * 1.10
WHERE c.nombre = 'Deportes';

-- 18. Actualizar cantidad de productos en categorías
UPDATE categorias c
SET c.cantidad_productos = (
    SELECT COUNT(*) 
    FROM productos p 
    WHERE p.categoria_id = c.id
);

-- ========================================
-- CONSULTAS DE ELIMINACIÓN
-- ========================================

-- 19. Eliminar productos sin stock
-- DELETE FROM productos WHERE stock = 0;

-- 20. Eliminar categorías sin productos
-- DELETE FROM categorias WHERE id NOT IN (SELECT DISTINCT categoria_id FROM productos);

-- ========================================
-- FIN DE CONSULTAS
-- ========================================
