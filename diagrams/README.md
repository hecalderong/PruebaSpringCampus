# Diagramas del Sistema

## Diagrama de Clases

```
┌─────────────────────────────────────────────────────────────────┐
│                    DIAGRAMA DE CLASES                            │
│                Sistema de Gestión de Productos                   │
└─────────────────────────────────────────────────────────────────┘

┌──────────────────────────┐         ┌──────────────────────────┐
│      Categoria           │         │        Producto          │
├──────────────────────────┤         ├──────────────────────────┤
│ - id: Long               │ 1     * │ - id: Long               │
│ - nombre: String         │◄────────┤ - nombre: String         │
│ - descripcion: String    │         │ - precio: Double         │
│ - presupuesto: Double    │         │ - stock: Integer         │
│ - cantidadProductos: Int │         │ - fechaCreacion: DateTime│
│ - fechaCreacion: DateTime│         │ - categoria: Categoria   │
│ - productos: List        │         │                          │
├──────────────────────────┤         ├──────────────────────────┤
│ + onCreate()             │         │ + onCreate()             │
│ + addProducto()          │         │ + getters/setters()      │
│ + removeProducto()       │         │                          │
│ + getters/setters()      │         │                          │
└──────────────────────────┘         └──────────────────────────┘
           ▲                                    ▲
           │                                    │
           │                                    │
┌──────────────────────────┐         ┌──────────────────────────┐
│  CategoriaRepository     │         │   ProductoRepository     │
├──────────────────────────┤         ├──────────────────────────┤
│ + findByNombre()         │         │ + findByNombre()         │
│ + findByPresupuesto...() │         │ + findByPrecioBetween()  │
│ + findByCantidad...()    │         │ + findByCategoriaId()    │
│ + existsByNombre()       │         │ + findByStockLessThan()  │
└──────────────────────────┘         └──────────────────────────┘
           ▲                                    ▲
           │                                    │
           │                                    │
┌──────────────────────────┐         ┌──────────────────────────┐
│   CategoriaService       │         │    ProductoService       │
├──────────────────────────┤         ├──────────────────────────┤
│ + crearCategoria()       │         │ + crearProducto()        │
│ + obtenerTodas()         │         │ + obtenerTodos()         │
│ + obtenerPorId()         │         │ + obtenerPorId()         │
│ + actualizarCategoria()  │         │ + actualizarProducto()   │
│ + eliminarCategoria()    │         │ + eliminarProducto()     │
│ + buscarPorNombre()      │         │ + buscarPorNombre()      │
│ + buscarPorPresupuesto() │         │ + buscarPorRangoPrecio() │
└──────────────────────────┘         └──────────────────────────┘
           ▲                                    ▲
           │                                    │
           │                                    │
┌──────────────────────────┐         ┌──────────────────────────┐
│  CategoriaController     │         │   ProductoController     │
├──────────────────────────┤         ├──────────────────────────┤
│ POST   /api/categorias   │         │ POST   /api/productos    │
│ GET    /api/categorias   │         │ GET    /api/productos    │
│ GET    /api/categorias/id│         │ GET    /api/productos/id │
│ PUT    /api/categorias/id│         │ PUT    /api/productos/id │
│ DELETE /api/categorias/id│         │ DELETE /api/productos/id │
│ GET    /nombre/{nombre}  │         │ GET    /nombre/{nombre}  │
│ GET    /presupuesto...   │         │ GET    /precio-entre     │
└──────────────────────────┘         └──────────────────────────┘

═══════════════════════════════════════════════════════════════════
ARQUITECTURA: Patrón en Capas (Layered Architecture)
═══════════════════════════════════════════════════════════════════

┌─────────────────────────────────────────────────────────────────┐
│                      CONTROLLER LAYER                            │
│          (Controladores REST - Puntos de entrada API)            │
└─────────────────────────────────────────────────────────────────┘
                              ↓
┌─────────────────────────────────────────────────────────────────┐
│                       SERVICE LAYER                              │
│              (Lógica de Negocio - Transacciones)                 │
└─────────────────────────────────────────────────────────────────┘
                              ↓
┌─────────────────────────────────────────────────────────────────┐
│                     REPOSITORY LAYER                             │
│              (Acceso a Datos - Consultas JPA)                    │
└─────────────────────────────────────────────────────────────────┘
                              ↓
┌─────────────────────────────────────────────────────────────────┐
│                       ENTITY LAYER                               │
│                (Entidades JPA - Modelo de Datos)                 │
└─────────────────────────────────────────────────────────────────┘
                              ↓
┌─────────────────────────────────────────────────────────────────┐
│                    DATABASE (MySQL)                              │
│                  (springboot_demo)                               │
└─────────────────────────────────────────────────────────────────┘
```

## Tipos de Datos Implementados

### Categoria
- ✓ **String**: nombre, descripcion
- ✓ **Double**: presupuesto
- ✓ **Integer**: cantidadProductos
- ✓ **DateTime**: fechaCreacion

### Producto
- ✓ **String**: nombre
- ✓ **Double**: precio
- ✓ **Integer**: stock
- ✓ **DateTime**: fechaCreacion

## Relación Entre Entidades

**Tipo de Relación**: ManyToOne (Muchos a Uno)
- Un **Producto** pertenece a una **Categoría** (ManyToOne)
- Una **Categoría** puede tener muchos **Productos** (OneToMany)

**Características**:
- Bidireccional
- Cascade: ALL
- OrphanRemoval: true
- FetchType: LAZY (en Producto)

## Consultas Personalizadas

### CategoriaRepository
1. `findByNombre(String)` - Buscar por nombre
2. `findByPresupuestoGreaterThan(Double)` - Buscar por presupuesto mayor a

### ProductoRepository
1. `findByNombre(String)` - Buscar por nombre
2. `findByPrecioBetween(Double, Double)` - Buscar por rango de precio

## Archivos PlantUML

Para generar imágenes de los diagramas, puedes usar:

1. **Online**: https://www.plantuml.com/plantuml/
2. **VS Code**: Extensión "PlantUML"
3. **Línea de comandos**: `java -jar plantuml.jar diagrama_clases.puml`

Los archivos `.puml` están en la carpeta `diagrams/`
