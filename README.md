# Spring Boot Demo - Gestión de Productos y Categorías

**Proyecto de demostración Spring Boot con arquitectura en capas, API REST completa y dockerización.**
  **Ejercicio práctico de Spring Boot**
**Configuración del Proyecto**
Cree un nuevo proyecto de Spring Boot utilizando Spring Initializer (https://start.spring.io/)
con las siguientes configuraciones:

* **Grupo**: com.campuslands
* **Artefacto**: springboot-demo
* **Dependencias**: Spring Web, Spring Data JPA, MySQL Driver
* **Packaging**: JAR
  
**Creación de una Entidad**
Cree una entidad dos entidades relacionas (Tema y tipo de relación a elección), en dichas
entidades se deben contener al menos un campo por cada tipo de dato de los siguientes:
* **String**
* **Double**
* **Integer**
* **DateTime**

**Repositorio y Servicio**
Cree un repositorio para gestionar las entidades. Luego, cree un servicio con CRUDS
completos para el diseño creado y dos consultas hechas a través de campos diferentes al id.
**Controlador**
Cree un controlador con los puntos finales (endpoints) necesarios para gestionar todos los
servicios mencionados en el punto anterior.
**Instrucciones**:
* Crea un proyecto de Spring Boot con las configuraciones especificadas.
* Implementa las entidades, repositorios, servicios y controladores según las
especificaciones dadas.
* Utiliza una base de datos MySQL para almacenar los datos.
* Asegúrate que el código esté organizado y documentado.
* Entrega el código fuente con el diagrama de clases (en formato de imagen), diagrama
relacional de base de datos y archivos SQL necesarios

---

## 📋 Descripción del Proyecto

Aplicación Spring Boot que implementa un sistema de gestión de **Productos** y **Categorías** con:

- ✅ **Arquitectura en capas**: Controller → Service → Repository → Entity
- ✅ **Dos entidades relacionadas**: Producto (ManyToOne) → Categoría
- ✅ **Todos los tipos de datos**: String, Double, Integer, DateTime
- ✅ **CRUD completo** para ambas entidades
- ✅ **Consultas personalizadas** por campos diferentes al ID
- ✅ **API REST** documentada
- ✅ **MySQL** con Docker
- ✅ **Volumen persistente** para datos

---

## 🏗️ Configuración del Proyecto

| Propiedad      | Valor                                |
|----------------|--------------------------------------|
| **Grupo**      | com.campuslands                      |
| **Artefacto**  | springboot-demo                      |
| **Packaging**  | JAR                                  |
| **Java**       | 17                                   |
| **Spring Boot**| 3.2.0                                |
| **Dependencias**| Spring Web, Spring Data JPA, MySQL Driver |

---

## 🚀 Inicio Rápido

### Prerrequisitos
- Docker y Docker Compose instalados

### Ejecutar la Aplicación

```bash
# 1. Dar permisos al script
chmod +x run.sh

# 2. Iniciar la aplicación
./run.sh start

# 3. Verificar estado
./run.sh status

# 4. Ver logs (opcional)
./run.sh logs

# 5. Probar la API
curl http://localhost:8080/api/categorias
curl http://localhost:8080/api/productos
```

### Detener la Aplicación

```bash
./run.sh stop
```

### Comandos Adicionales

```bash
./run.sh restart    # Reiniciar
./run.sh test       # Ejecutar pruebas
./run.sh mysql      # Acceder a MySQL
./run.sh clean      # Limpiar todo (incluye volúmenes)
./run.sh help       # Ver ayuda
```

---

## 📊 Modelo de Datos

### Entidad: Categoria

| Campo              | Tipo       | Descripción                           |
|--------------------|------------|---------------------------------------|
| id                 | Long       | Identificador único (PK)              |
| nombre             | String     | Nombre de la categoría (UNIQUE) ✓     |
| descripcion        | String     | Descripción ✓                         |
| presupuesto        | Double     | Presupuesto asignado ✓                |
| cantidadProductos  | Integer    | Cantidad de productos ✓               |
| fechaCreacion      | DateTime   | Fecha de creación ✓                   |

### Entidad: Producto

| Campo          | Tipo       | Descripción                      |
|----------------|------------|----------------------------------|
| id             | Long       | Identificador único (PK)         |
| nombre         | String     | Nombre del producto ✓            |
| precio         | Double     | Precio del producto ✓            |
| stock          | Integer    | Stock disponible ✓               |
| fechaCreacion  | DateTime   | Fecha de creación ✓              |
| categoria_id   | Long       | Categoría (FK)                   |

### Relación
- **Tipo**: ManyToOne (Muchos productos → Una categoría)
- **Cardinalidad**: 1:N
- **Integridad**: ON DELETE CASCADE

---

## 🔌 API REST Endpoints

**Base URL**: `http://localhost:8080/api`

### Categorías

| Método | Endpoint                                   | Descripción                          |
|--------|-------------------------------------------|--------------------------------------|
| GET    | `/categorias`                             | Listar todas                         |
| GET    | `/categorias/{id}`                        | Obtener por ID                       |
| POST   | `/categorias`                             | Crear categoría                      |
| PUT    | `/categorias/{id}`                        | Actualizar                           |
| DELETE | `/categorias/{id}`                        | Eliminar                             |
| GET    | `/categorias/nombre/{nombre}` ⭐          | **Consulta 1**: Buscar por nombre    |
| GET    | `/categorias/presupuesto-mayor/{valor}` ⭐ | **Consulta 2**: Por presupuesto     |

### Productos

| Método | Endpoint                                   | Descripción                          |
|--------|-------------------------------------------|--------------------------------------|
| GET    | `/productos`                              | Listar todos                         |
| GET    | `/productos/{id}`                         | Obtener por ID                       |
| POST   | `/productos`                              | Crear producto                       |
| PUT    | `/productos/{id}`                         | Actualizar                           |
| DELETE | `/productos/{id}`                         | Eliminar                             |
| GET    | `/productos/nombre/{nombre}` ⭐           | **Consulta 1**: Buscar por nombre    |
| GET    | `/productos/precio-entre?min=X&max=Y` ⭐  | **Consulta 2**: Por rango de precio  |
| GET    | `/productos/categoria/{id}`               | Por categoría                        |
| GET    | `/productos/stock-bajo/{valor}`           | Stock bajo                           |
| GET    | `/productos/buscar?texto={texto}`         | Buscar por texto                     |

⭐ = Consultas personalizadas requeridas (campos diferentes al ID)

---

## 💡 Ejemplos de Uso

### Crear Categoría
```bash
curl -X POST http://localhost:8080/api/categorias \
  -H "Content-Type: application/json" \
  -d '{
    "nombre": "Electrónica",
    "descripcion": "Productos electrónicos",
    "presupuesto": 50000.00,
    "cantidadProductos": 0
  }'
```

**Respuesta** (201 Created):
```json
{
  "id": 1,
  "nombre": "Electrónica",
  "descripcion": "Productos electrónicos",
  "presupuesto": 50000.0,
  "cantidadProductos": 0,
  "fechaCreacion": "2025-12-23T10:30:00"
}
```

### Crear Producto
```bash
curl -X POST http://localhost:8080/api/productos \
  -H "Content-Type: application/json" \
  -d '{
    "nombre": "Laptop HP",
    "precio": 1500.99,
    "stock": 25,
    "categoria": {"id": 1}
  }'
```

### Consultas Personalizadas

```bash
# Buscar categoría por nombre (Consulta personalizada 1)
curl http://localhost:8080/api/categorias/nombre/Electrónica

# Buscar por presupuesto mayor a 30000 (Consulta personalizada 2)
curl http://localhost:8080/api/categorias/presupuesto-mayor/30000

# Buscar producto por nombre (Consulta personalizada 1)
curl "http://localhost:8080/api/productos/nombre/Laptop%20HP"

# Buscar productos por rango de precio (Consulta personalizada 2)
curl "http://localhost:8080/api/productos/precio-entre?min=100&max=500"
```

---

## 🗄️ Base de Datos

### Conexión MySQL

```
Host:     localhost
Puerto:   3307 (externo) / 3306 (interno)
Database: springboot_demo
Usuario:  root
Password: root123
```

### Acceder a MySQL

```bash
# Opción 1: Con el script
./run.sh mysql

# Opción 2: Directo
docker exec -it springboot-mysql mysql -uroot -proot123 springboot_demo
```

### Scripts SQL

- **`database/init.sql`**: Creación de tablas y datos iniciales
- **`database/queries.sql`**: 20+ consultas de ejemplo

### Consultas Básicas

```sql
-- Ver todas las categorías
SELECT * FROM categorias;

-- Ver todos los productos con su categoría
SELECT p.nombre, p.precio, c.nombre AS categoria
FROM productos p
JOIN categorias c ON p.categoria_id = c.id;

-- Productos más caros
SELECT nombre, precio FROM productos ORDER BY precio DESC LIMIT 10;
```

---

## 🐳 Docker

### Estructura de Contenedores

```
┌─────────────────────┐      ┌─────────────────────┐
│  springboot-app     │─────▶│  springboot-mysql   │
│  Puerto: 8080       │      │  Puerto: 3306/3307  │
└─────────────────────┘      └──────────┬──────────┘
                                        │
                                        ▼
                             ┌────────────────────┐
                             │   mysql-data       │
                             │ (Volumen Persistente)│
                             └────────────────────┘
```

### Comandos Docker

```bash
# Iniciar
docker-compose up -d

# Ver logs
docker-compose logs -f

# Detener
docker-compose down

# Reconstruir
docker-compose up -d --build

# Limpiar todo (incluye datos)
docker-compose down -v
```

### Volumen Persistente

Los datos de MySQL se almacenan en el volumen `mysql-data` y persisten incluso si se detienen los contenedores.

```bash
# Ver volúmenes
docker volume ls

# Inspeccionar volumen
docker volume inspect pruebaspring_mysql-data
```

---

## 📁 Estructura del Proyecto

```
PruebaSpringCampus/
├── src/
│   └── main/
│       ├── java/com/campuslands/springbootdemo/
│       │   ├── entity/                # Entidades JPA
│       │   │   ├── Categoria.java
│       │   │   └── Producto.java
│       │   ├── repository/            # Repositorios JPA
│       │   │   ├── CategoriaRepository.java
│       │   │   └── ProductoRepository.java
│       │   ├── service/               # Servicios (lógica de negocio)
│       │   │   ├── CategoriaService.java
│       │   │   └── ProductoService.java
│       │   ├── controller/            # Controladores REST
│       │   │   ├── CategoriaController.java
│       │   │   └── ProductoController.java
│       │   └── SpringbootDemoApplication.java
│       └── resources/
│           ├── application.properties
│           └── schema.sql
├── database/
│   ├── init.sql                       # Script de inicialización
│   └── queries.sql                    # Consultas de ejemplo
├── diagrams/
│   ├── diagrama_clases.puml           # Diagrama de clases
│   ├── diagrama_relacional.puml       # Diagrama relacional
│   ├── DIAGRAMA_RELACIONAL.md         # Diagrama ER en texto
│   └── README.md                      # Documentación de diagramas
├── docker-compose.yml                 # Orquestación Docker
├── Dockerfile                         # Imagen de la aplicación
├── pom.xml                            # Configuración Maven
├── run.sh                             # Script de gestión
└── README.md                          # Este archivo
```

---

## 📈 Diagramas

### Diagrama de Clases

Ubicación: `diagrams/diagrama_clases.puml`

```
┌──────────────┐     1    *  ┌──────────────┐
│  Categoria   │◄────────────│   Producto   │
├──────────────┤             ├──────────────┤
│ + id         │             │ + id         │
│ + nombre     │             │ + nombre     │
│ + presupuesto│             │ + precio     │
│ + cantidad   │             │ + stock      │
│ + fecha      │             │ + fecha      │
└──────────────┘             │ + categoria  │
                             └──────────────┘
```

### Diagrama Relacional (ER)

Ubicación: `diagrams/diagrama_relacional.puml`, `diagrams/DIAGRAMA_RELACIONAL.md`

**Para generar imágenes**:
1. Usar https://www.plantuml.com/plantuml/
2. Extensión PlantUML en VS Code
3. Ver archivos en la carpeta `diagrams/`

---

## ✅ Cumplimiento de Requisitos

| Requisito                               | Estado | Detalle                                |
|-----------------------------------------|--------|----------------------------------------|
| Configuración (com.campuslands)         | ✅     | Grupo y artefacto configurados         |
| Dependencias (Web, JPA, MySQL)          | ✅     | Todas incluidas en pom.xml             |
| Packaging JAR                           | ✅     | Configurado en pom.xml                 |
| 2 Entidades relacionadas                | ✅     | Producto (ManyToOne) Categoria         |
| Tipos de datos (String/Double/Int/Date) | ✅     | Todos implementados en ambas entidades |
| Repositorios con consultas              | ✅     | 2 consultas personalizadas por entidad |
| CRUD completo en servicios              | ✅     | Create, Read, Update, Delete           |
| Controladores REST                      | ✅     | Todos los endpoints implementados      |
| MySQL configurado                       | ✅     | Con Docker y scripts SQL               |
| Dockerización completa                  | ✅     | Dockerfile + docker-compose.yml        |
| Volumen persistente                     | ✅     | mysql-data configurado                 |
| Diagrama de clases                      | ✅     | PlantUML en diagrams/                  |
| Diagrama relacional                     | ✅     | PlantUML + ASCII en diagrams/          |
| Código organizado                       | ✅     | Arquitectura en capas                  |
| Código documentado                      | ✅     | JavaDoc en todas las clases            |

---

## 🧪 Pruebas

### Pruebas Automáticas

```bash
./run.sh test
```

### Verificación Manual

```bash
# 1. Verificar que la aplicación está corriendo
./run.sh status

# 2. Listar categorías (debe devolver datos)
curl http://localhost:8080/api/categorias

# 3. Listar productos (debe devolver datos)
curl http://localhost:8080/api/productos

# 4. Probar consulta personalizada
curl http://localhost:8080/api/categorias/nombre/Electrónica
```

---

## 🔧 Solución de Problemas

### Puerto 8080 ocupado
```bash
# Cambiar puerto en docker-compose.yml
ports:
  - "8081:8080"
```

### MySQL no inicia
```bash
# Ver logs
docker logs springboot-mysql

# Reiniciar
docker-compose restart mysql
```

### La API no responde
```bash
# Ver logs de la aplicación
./run.sh logs

# Verificar contenedores
./run.sh status
```

---

## 🛠️ Tecnologías Utilizadas

- **Java 17**
- **Spring Boot 3.2.0**
- **Spring Data JPA** - Persistencia de datos
- **Spring Web** - API REST
- **MySQL 8.0** - Base de datos
- **Lombok** - Reducción de código boilerplate
- **Docker & Docker Compose** - Contenedorización
- **Maven** - Gestión de dependencias

---

## 📝 Notas Importantes

1. **Persistencia de Datos**: Los datos se mantienen en el volumen `mysql-data` incluso después de detener los contenedores
2. **Consultas Personalizadas**: Implementadas en repositorios y expuestas en controladores REST
3. **Validaciones**: Implementadas con Bean Validation en entidades
4. **Relación Bidireccional**: Correctamente implementada con `@JsonManagedReference` y `@JsonBackReference`

---

## 👥 Autor

**Hugo Enrique Calderon Giron** - Ejercicio práctico de Spring Boot - Marzo 2026

---

## 📚 Referencias

- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [Spring Data JPA](https://spring.io/projects/spring-data-jpa)
- [MySQL Documentation](https://dev.mysql.com/doc/)
- [Docker Documentation](https://docs.docker.com/)

---

**¡Proyecto completado con éxito!** ✨

Para más detalles, consulta la carpeta `diagrams/` y los scripts SQL en `database/`.
