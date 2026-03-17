# Diagrama Relacional de Base de Datos

## Esquema de la Base de Datos: springboot_demo

```
┌─────────────────────────────────────────────────────────────────────────┐
│                    DIAGRAMA RELACIONAL (ER)                              │
│                      springboot_demo Database                            │
└─────────────────────────────────────────────────────────────────────────┘


╔═══════════════════════════════════════════╗
║           CATEGORIAS                       ║
╠═══════════════════════════════════════════╣
║ PK │ id                 BIGINT             ║
║────┼───────────────────────────────────────║
║    │ nombre             VARCHAR(100) UNIQUE║
║    │ descripcion        VARCHAR(500)       ║
║    │ presupuesto        DOUBLE NOT NULL    ║
║    │ cantidad_productos INT DEFAULT 0      ║
║    │ fecha_creacion     DATETIME NOT NULL  ║
╠═══════════════════════════════════════════╣
║ Índices:                                   ║
║  - idx_nombre                              ║
║  - idx_presupuesto                         ║
║  - idx_fecha_creacion                      ║
╚═══════════════════════════════════════════╝
                    │
                    │ 1
                    │
                    │ tiene
                    │
                    │ *
                    ▼
╔═══════════════════════════════════════════╗
║            PRODUCTOS                       ║
╠═══════════════════════════════════════════╣
║ PK │ id              BIGINT                ║
║────┼───────────────────────────────────────║
║    │ nombre          VARCHAR(150) NOT NULL ║
║    │ precio          DOUBLE NOT NULL       ║
║    │ stock           INT NOT NULL          ║
║    │ fecha_creacion  DATETIME NOT NULL     ║
║ FK │ categoria_id    BIGINT NOT NULL       ║
╠═══════════════════════════════════════════╣
║ Índices:                                   ║
║  - idx_nombre                              ║
║  - idx_precio                              ║
║  - idx_stock                               ║
║  - idx_categoria                           ║
║  - idx_fecha_creacion                      ║
╠═══════════════════════════════════════════╣
║ Restricciones:                             ║
║  - FK: categoria_id → categorias(id)       ║
║  - ON DELETE CASCADE                       ║
║  - ON UPDATE CASCADE                       ║
╚═══════════════════════════════════════════╝


═══════════════════════════════════════════════════════════════════════════
                            CARDINALIDAD
═══════════════════════════════════════════════════════════════════════════

  CATEGORIAS (1) ──────── (*) PRODUCTOS
  
  • Una CATEGORÍA puede tener CERO o MUCHOS productos
  • Un PRODUCTO pertenece a UNA y solo UNA categoría


═══════════════════════════════════════════════════════════════════════════
                         TIPOS DE DATOS
═══════════════════════════════════════════════════════════════════════════

CATEGORIAS:
  ✓ String  : nombre, descripcion
  ✓ Double  : presupuesto
  ✓ Integer : cantidad_productos
  ✓ DateTime: fecha_creacion

PRODUCTOS:
  ✓ String  : nombre
  ✓ Double  : precio
  ✓ Integer : stock
  ✓ DateTime: fecha_creacion


═══════════════════════════════════════════════════════════════════════════
                    INTEGRIDAD REFERENCIAL
═══════════════════════════════════════════════════════════════════════════

CONSTRAINT fk_producto_categoria
  FOREIGN KEY (categoria_id) 
  REFERENCES categorias(id)
  ON DELETE CASCADE    ← Si se elimina una categoría, se eliminan sus productos
  ON UPDATE CASCADE    ← Si se actualiza el ID, se actualiza en productos


═══════════════════════════════════════════════════════════════════════════
                          ÍNDICES CREADOS
═══════════════════════════════════════════════════════════════════════════

CATEGORIAS:
  - PRIMARY KEY (id)
  - UNIQUE KEY (nombre)
  - INDEX idx_nombre (nombre)
  - INDEX idx_presupuesto (presupuesto)
  - INDEX idx_fecha_creacion (fecha_creacion)

PRODUCTOS:
  - PRIMARY KEY (id)
  - INDEX idx_nombre (nombre)
  - INDEX idx_precio (precio)
  - INDEX idx_stock (stock)
  - INDEX idx_categoria (categoria_id)
  - INDEX idx_fecha_creacion (fecha_creacion)
  - FOREIGN KEY (categoria_id)


═══════════════════════════════════════════════════════════════════════════
                      CONSULTAS OPTIMIZADAS
═══════════════════════════════════════════════════════════════════════════

Los índices permiten optimizar las siguientes consultas:

1. Buscar categoría por nombre (UNIQUE INDEX)
2. Buscar categorías por presupuesto mayor a X (INDEX)
3. Buscar producto por nombre (INDEX)
4. Buscar productos por rango de precio (INDEX)
5. Buscar productos por categoría (FK INDEX)
6. Buscar productos con stock bajo (INDEX)
7. Consultas por fecha de creación (INDEX)


═══════════════════════════════════════════════════════════════════════════
                    EJEMPLO DE DATOS
═══════════════════════════════════════════════════════════════════════════

CATEGORIAS:
┌────┬─────────────┬─────────────┬────────────┬──────────────────┬─────────────────────┐
│ id │   nombre    │ descripcion │ presupuesto│cantidad_productos│   fecha_creacion    │
├────┼─────────────┼─────────────┼────────────┼──────────────────┼─────────────────────┤
│ 1  │ Electrónica │ Productos...│  50000.00  │        7         │ 2025-12-23 10:00:00 │
│ 2  │ Ropa        │ Ropa y...   │  30000.00  │        5         │ 2025-12-23 10:00:00 │
│ 3  │ Hogar       │ Artículos...│  25000.00  │        5         │ 2025-12-23 10:00:00 │
│ 4  │ Deportes    │ Equipamient │  20000.00  │        5         │ 2025-12-23 10:00:00 │
└────┴─────────────┴─────────────┴────────────┴──────────────────┴─────────────────────┘

PRODUCTOS:
┌────┬──────────────────────┬─────────┬───────┬─────────────────────┬──────────────┐
│ id │       nombre         │ precio  │ stock │   fecha_creacion    │ categoria_id │
├────┼──────────────────────┼─────────┼───────┼─────────────────────┼──────────────┤
│ 1  │ Laptop HP Pavilion   │ 1500.99 │  25   │ 2025-12-23 10:30:00 │      1       │
│ 2  │ Mouse Logitech       │   99.99 │ 100   │ 2025-12-23 10:30:00 │      1       │
│ 8  │ Camiseta Nike        │   45.50 │ 200   │ 2025-12-23 11:00:00 │      2       │
│ 13 │ Lámpara LED          │   35.99 │  80   │ 2025-12-23 11:30:00 │      3       │
│ 18 │ Balón de Fútbol      │   25.99 │ 120   │ 2025-12-23 12:00:00 │      4       │
└────┴──────────────────────┴─────────┴───────┴─────────────────────┴──────────────┘


═══════════════════════════════════════════════════════════════════════════
                    MOTOR DE BASE DE DATOS
═══════════════════════════════════════════════════════════════════════════

ENGINE: InnoDB
CHARSET: utf8mb4
COLLATE: utf8mb4_unicode_ci

Características:
  • Transacciones ACID
  • Integridad referencial
  • Recuperación ante fallos
  • Soporte Unicode completo

```

## Herramientas para Visualizar

1. **MySQL Workbench**: Puede importar el esquema y generar diagramas ER automáticamente
2. **DBeaver**: Cliente universal con generación de diagramas
3. **PlantUML**: Archivo `diagrama_relacional.puml` en este directorio
4. **dbdiagram.io**: Herramienta online para crear diagramas

## Exportar Esquema desde MySQL

```bash
# Conectar a MySQL
docker exec -it springboot-mysql mysql -uroot -proot123 springboot_demo

# Ver estructura de tablas
SHOW TABLES;
DESCRIBE categorias;
DESCRIBE productos;

# Exportar esquema
mysqldump -uroot -proot123 --no-data springboot_demo > schema.sql
```
