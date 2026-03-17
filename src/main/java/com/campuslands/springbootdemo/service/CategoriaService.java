package com.campuslands.springbootdemo.service;

import com.campuslands.springbootdemo.entity.Categoria;
import com.campuslands.springbootdemo.repository.CategoriaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * Servicio que implementa la lógica de negocio para Categoria
 * Proporciona operaciones CRUD completas y consultas personalizadas
 * 
 * @author Campus Lands
 */
@Service
@Transactional
public class CategoriaService {

    private final CategoriaRepository categoriaRepository;

    @Autowired
    public CategoriaService(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    /**
     * CREATE: Crear una nueva categoría
     * 
     * @param categoria Categoría a crear
     * @return Categoría creada
     * @throws IllegalArgumentException si ya existe una categoría con el mismo nombre
     */
    public Categoria crearCategoria(Categoria categoria) {
        if (categoriaRepository.existsByNombre(categoria.getNombre())) {
            throw new IllegalArgumentException("Ya existe una categoría con el nombre: " + categoria.getNombre());
        }
        return categoriaRepository.save(categoria);
    }

    /**
     * READ: Obtener todas las categorías
     * 
     * @return Lista de todas las categorías
     */
    @Transactional(readOnly = true)
    public List<Categoria> obtenerTodasCategorias() {
        return categoriaRepository.findAll();
    }

    /**
     * READ: Obtener una categoría por ID
     * 
     * @param id ID de la categoría
     * @return Optional con la categoría si existe
     */
    @Transactional(readOnly = true)
    public Optional<Categoria> obtenerCategoriaPorId(Long id) {
        return categoriaRepository.findById(id);
    }

    /**
     * UPDATE: Actualizar una categoría existente
     * 
     * @param id ID de la categoría a actualizar
     * @param categoriaActualizada Datos actualizados
     * @return Categoría actualizada
     * @throws RuntimeException si la categoría no existe
     */
    public Categoria actualizarCategoria(Long id, Categoria categoriaActualizada) {
        return categoriaRepository.findById(id)
                .map(categoria -> {
                    categoria.setNombre(categoriaActualizada.getNombre());
                    categoria.setDescripcion(categoriaActualizada.getDescripcion());
                    categoria.setPresupuesto(categoriaActualizada.getPresupuesto());
                    categoria.setCantidadProductos(categoriaActualizada.getCantidadProductos());
                    return categoriaRepository.save(categoria);
                })
                .orElseThrow(() -> new RuntimeException("Categoría no encontrada con id: " + id));
    }

    /**
     * DELETE: Eliminar una categoría por ID
     * 
     * @param id ID de la categoría a eliminar
     * @throws RuntimeException si la categoría no existe
     */
    public void eliminarCategoria(Long id) {
        if (!categoriaRepository.existsById(id)) {
            throw new RuntimeException("Categoría no encontrada con id: " + id);
        }
        categoriaRepository.deleteById(id);
    }

    /**
     * CONSULTA PERSONALIZADA 1: Buscar categoría por nombre
     * 
     * @param nombre Nombre de la categoría
     * @return Optional con la categoría si existe
     */
    @Transactional(readOnly = true)
    public Optional<Categoria> buscarPorNombre(String nombre) {
        return categoriaRepository.findByNombre(nombre);
    }

    /**
     * CONSULTA PERSONALIZADA 2: Buscar categorías con presupuesto mayor a un valor
     * 
     * @param presupuesto Presupuesto mínimo
     * @return Lista de categorías
     */
    @Transactional(readOnly = true)
    public List<Categoria> buscarPorPresupuestoMayorA(Double presupuesto) {
        return categoriaRepository.findByPresupuestoGreaterThan(presupuesto);
    }

    /**
     * Verificar si existe una categoría
     * 
     * @param id ID de la categoría
     * @return true si existe, false en caso contrario
     */
    @Transactional(readOnly = true)
    public boolean existeCategoria(Long id) {
        return categoriaRepository.existsById(id);
    }
}
