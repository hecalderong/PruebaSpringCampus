package com.campuslands.springbootdemo.controller;

import com.campuslands.springbootdemo.entity.Producto;
import com.campuslands.springbootdemo.service.ProductoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador REST para gestionar las operaciones de Producto
 * Proporciona endpoints para CRUD y consultas personalizadas
 * 
 * @author Campus Lands
 */
@RestController
@RequestMapping("/api/productos")
@CrossOrigin(origins = "*")
public class ProductoController {

    private final ProductoService productoService;

    @Autowired
    public ProductoController(ProductoService productoService) {
        this.productoService = productoService;
    }

    /**
     * CREATE: Crear un nuevo producto
     * POST /api/productos
     * 
     * @param producto Producto a crear
     * @return ResponseEntity con el producto creado
     */
    @PostMapping
    public ResponseEntity<?> crearProducto(@Valid @RequestBody Producto producto) {
        try {
            Producto nuevoProducto = productoService.crearProducto(producto);
            return new ResponseEntity<>(nuevoProducto, HttpStatus.CREATED);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    /**
     * READ: Obtener todos los productos
     * GET /api/productos
     * 
     * @return Lista de todos los productos
     */
    @GetMapping
    public ResponseEntity<List<Producto>> obtenerTodosProductos() {
        List<Producto> productos = productoService.obtenerTodosProductos();
        return ResponseEntity.ok(productos);
    }

    /**
     * READ: Obtener un producto por ID
     * GET /api/productos/{id}
     * 
     * @param id ID del producto
     * @return ResponseEntity con el producto encontrado
     */
    @GetMapping("/{id}")
    public ResponseEntity<?> obtenerProductoPorId(@PathVariable Long id) {
        return productoService.obtenerProductoPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * UPDATE: Actualizar un producto
     * PUT /api/productos/{id}
     * 
     * @param id ID del producto a actualizar
     * @param producto Datos actualizados
     * @return ResponseEntity con el producto actualizado
     */
    @PutMapping("/{id}")
    public ResponseEntity<?> actualizarProducto(@PathVariable Long id, 
                                                @Valid @RequestBody Producto producto) {
        try {
            Producto productoActualizado = productoService.actualizarProducto(id, producto);
            return ResponseEntity.ok(productoActualizado);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * DELETE: Eliminar un producto
     * DELETE /api/productos/{id}
     * 
     * @param id ID del producto a eliminar
     * @return ResponseEntity sin contenido
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminarProducto(@PathVariable Long id) {
        try {
            productoService.eliminarProducto(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * CONSULTA PERSONALIZADA 1: Buscar producto por nombre
     * GET /api/productos/nombre/{nombre}
     * 
     * @param nombre Nombre del producto
     * @return ResponseEntity con el producto encontrado
     */
    @GetMapping("/nombre/{nombre}")
    public ResponseEntity<?> buscarPorNombre(@PathVariable String nombre) {
        return productoService.buscarPorNombre(nombre)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * CONSULTA PERSONALIZADA 2: Buscar productos en un rango de precio
     * GET /api/productos/precio-entre?min={min}&max={max}
     * 
     * @param min Precio mínimo
     * @param max Precio máximo
     * @return Lista de productos
     */
    @GetMapping("/precio-entre")
    public ResponseEntity<List<Producto>> buscarPorRangoPrecio(
            @RequestParam Double min, 
            @RequestParam Double max) {
        List<Producto> productos = productoService.buscarPorRangoPrecio(min, max);
        return ResponseEntity.ok(productos);
    }

    /**
     * Buscar productos por categoría
     * GET /api/productos/categoria/{categoriaId}
     * 
     * @param categoriaId ID de la categoría
     * @return Lista de productos
     */
    @GetMapping("/categoria/{categoriaId}")
    public ResponseEntity<List<Producto>> buscarPorCategoria(@PathVariable Long categoriaId) {
        List<Producto> productos = productoService.buscarPorCategoria(categoriaId);
        return ResponseEntity.ok(productos);
    }

    /**
     * Buscar productos con stock bajo
     * GET /api/productos/stock-bajo/{stockMinimo}
     * 
     * @param stockMinimo Stock mínimo
     * @return Lista de productos
     */
    @GetMapping("/stock-bajo/{stockMinimo}")
    public ResponseEntity<List<Producto>> buscarPorStockBajo(@PathVariable Integer stockMinimo) {
        List<Producto> productos = productoService.buscarPorStockBajo(stockMinimo);
        return ResponseEntity.ok(productos);
    }

    /**
     * Buscar productos por texto
     * GET /api/productos/buscar?texto={texto}
     * 
     * @param texto Texto a buscar
     * @return Lista de productos
     */
    @GetMapping("/buscar")
    public ResponseEntity<List<Producto>> buscarPorTexto(@RequestParam String texto) {
        List<Producto> productos = productoService.buscarPorTexto(texto);
        return ResponseEntity.ok(productos);
    }
}
