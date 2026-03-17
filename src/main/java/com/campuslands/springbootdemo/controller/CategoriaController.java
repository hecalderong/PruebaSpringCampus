package com.campuslands.springbootdemo.controller;

import com.campuslands.springbootdemo.entity.Categoria;
import com.campuslands.springbootdemo.service.CategoriaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador REST para gestionar las operaciones de Categoria
 * Proporciona endpoints para CRUD y consultas personalizadas
 * 
 * @author Campus Lands
 */
@RestController
@RequestMapping("/api/categorias")
@CrossOrigin(origins = "*")
public class CategoriaController {

    private final CategoriaService categoriaService;

    @Autowired
    public CategoriaController(CategoriaService categoriaService) {
        this.categoriaService = categoriaService;
    }

    /**
     * CREATE: Crear una nueva categoría
     * POST /api/categorias
     * 
     * @param categoria Categoría a crear
     * @return ResponseEntity con la categoría creada
     */
    @PostMapping
    public ResponseEntity<?> crearCategoria(@Valid @RequestBody Categoria categoria) {
        try {
            Categoria nuevaCategoria = categoriaService.crearCategoria(categoria);
            return new ResponseEntity<>(nuevaCategoria, HttpStatus.CREATED);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    /**
     * READ: Obtener todas las categorías
     * GET /api/categorias
     * 
     * @return Lista de todas las categorías
     */
    @GetMapping
    public ResponseEntity<List<Categoria>> obtenerTodasCategorias() {
        List<Categoria> categorias = categoriaService.obtenerTodasCategorias();
        return ResponseEntity.ok(categorias);
    }

    /**
     * READ: Obtener una categoría por ID
     * GET /api/categorias/{id}
     * 
     * @param id ID de la categoría
     * @return ResponseEntity con la categoría encontrada
     */
    @GetMapping("/{id}")
    public ResponseEntity<?> obtenerCategoriaPorId(@PathVariable Long id) {
        return categoriaService.obtenerCategoriaPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * UPDATE: Actualizar una categoría
     * PUT /api/categorias/{id}
     * 
     * @param id ID de la categoría a actualizar
     * @param categoria Datos actualizados
     * @return ResponseEntity con la categoría actualizada
     */
    @PutMapping("/{id}")
    public ResponseEntity<?> actualizarCategoria(@PathVariable Long id, 
                                                  @Valid @RequestBody Categoria categoria) {
        try {
            Categoria categoriaActualizada = categoriaService.actualizarCategoria(id, categoria);
            return ResponseEntity.ok(categoriaActualizada);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * DELETE: Eliminar una categoría
     * DELETE /api/categorias/{id}
     * 
     * @param id ID de la categoría a eliminar
     * @return ResponseEntity sin contenido
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminarCategoria(@PathVariable Long id) {
        try {
            categoriaService.eliminarCategoria(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * CONSULTA PERSONALIZADA 1: Buscar categoría por nombre
     * GET /api/categorias/nombre/{nombre}
     * 
     * @param nombre Nombre de la categoría
     * @return ResponseEntity con la categoría encontrada
     */
    @GetMapping("/nombre/{nombre}")
    public ResponseEntity<?> buscarPorNombre(@PathVariable String nombre) {
        return categoriaService.buscarPorNombre(nombre)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * CONSULTA PERSONALIZADA 2: Buscar categorías con presupuesto mayor a un valor
     * GET /api/categorias/presupuesto-mayor/{presupuesto}
     * 
     * @param presupuesto Presupuesto mínimo
     * @return Lista de categorías
     */
    @GetMapping("/presupuesto-mayor/{presupuesto}")
    public ResponseEntity<List<Categoria>> buscarPorPresupuestoMayor(@PathVariable Double presupuesto) {
        List<Categoria> categorias = categoriaService.buscarPorPresupuestoMayorA(presupuesto);
        return ResponseEntity.ok(categorias);
    }
}
