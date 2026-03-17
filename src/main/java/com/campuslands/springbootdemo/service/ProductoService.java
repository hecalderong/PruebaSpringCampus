package com.campuslands.springbootdemo.service;

import com.campuslands.springbootdemo.entity.Producto;
import com.campuslands.springbootdemo.entity.Categoria;
import com.campuslands.springbootdemo.repository.ProductoRepository;
import com.campuslands.springbootdemo.repository.CategoriaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * Servicio que implementa la lógica de negocio para Producto
 * Proporciona operaciones CRUD completas y consultas personalizadas
 * 
 * @author Campus Lands
 */
@Service
@Transactional
public class ProductoService {

    private final ProductoRepository productoRepository;
    private final CategoriaRepository categoriaRepository;

    @Autowired
    public ProductoService(ProductoRepository productoRepository, CategoriaRepository categoriaRepository) {
        this.productoRepository = productoRepository;
        this.categoriaRepository = categoriaRepository;
    }

    /**
     * CREATE: Crear un nuevo producto
     * 
     * @param producto Producto a crear
     * @return Producto creado
     * @throws RuntimeException si la categoría no existe
     */
    public Producto crearProducto(Producto producto) {
        if (producto.getCategoria() != null && producto.getCategoria().getId() != null) {
            Categoria categoria = categoriaRepository.findById(producto.getCategoria().getId())
                    .orElseThrow(() -> new RuntimeException("Categoría no encontrada con id: " + producto.getCategoria().getId()));
            producto.setCategoria(categoria);
        }
        return productoRepository.save(producto);
    }

    /**
     * READ: Obtener todos los productos
     * 
     * @return Lista de todos los productos
     */
    @Transactional(readOnly = true)
    public List<Producto> obtenerTodosProductos() {
        return productoRepository.findAll();
    }

    /**
     * READ: Obtener un producto por ID
     * 
     * @param id ID del producto
     * @return Optional con el producto si existe
     */
    @Transactional(readOnly = true)
    public Optional<Producto> obtenerProductoPorId(Long id) {
        return productoRepository.findById(id);
    }

    /**
     * UPDATE: Actualizar un producto existente
     * 
     * @param id ID del producto a actualizar
     * @param productoActualizado Datos actualizados
     * @return Producto actualizado
     * @throws RuntimeException si el producto no existe
     */
    public Producto actualizarProducto(Long id, Producto productoActualizado) {
        return productoRepository.findById(id)
                .map(producto -> {
                    producto.setNombre(productoActualizado.getNombre());
                    producto.setPrecio(productoActualizado.getPrecio());
                    producto.setStock(productoActualizado.getStock());
                    
                    if (productoActualizado.getCategoria() != null && productoActualizado.getCategoria().getId() != null) {
                        Categoria categoria = categoriaRepository.findById(productoActualizado.getCategoria().getId())
                                .orElseThrow(() -> new RuntimeException("Categoría no encontrada"));
                        producto.setCategoria(categoria);
                    }
                    
                    return productoRepository.save(producto);
                })
                .orElseThrow(() -> new RuntimeException("Producto no encontrado con id: " + id));
    }

    /**
     * DELETE: Eliminar un producto por ID
     * 
     * @param id ID del producto a eliminar
     * @throws RuntimeException si el producto no existe
     */
    public void eliminarProducto(Long id) {
        if (!productoRepository.existsById(id)) {
            throw new RuntimeException("Producto no encontrado con id: " + id);
        }
        productoRepository.deleteById(id);
    }

    /**
     * CONSULTA PERSONALIZADA 1: Buscar producto por nombre
     * 
     * @param nombre Nombre del producto
     * @return Optional con el producto si existe
     */
    @Transactional(readOnly = true)
    public Optional<Producto> buscarPorNombre(String nombre) {
        return productoRepository.findByNombre(nombre);
    }

    /**
     * CONSULTA PERSONALIZADA 2: Buscar productos en un rango de precio
     * 
     * @param precioMin Precio mínimo
     * @param precioMax Precio máximo
     * @return Lista de productos
     */
    @Transactional(readOnly = true)
    public List<Producto> buscarPorRangoPrecio(Double precioMin, Double precioMax) {
        return productoRepository.findByPrecioBetween(precioMin, precioMax);
    }

    /**
     * Buscar productos por categoría
     * 
     * @param categoriaId ID de la categoría
     * @return Lista de productos
     */
    @Transactional(readOnly = true)
    public List<Producto> buscarPorCategoria(Long categoriaId) {
        return productoRepository.findByCategoriaId(categoriaId);
    }

    /**
     * Buscar productos con stock bajo
     * 
     * @param stockMinimo Stock mínimo
     * @return Lista de productos
     */
    @Transactional(readOnly = true)
    public List<Producto> buscarPorStockBajo(Integer stockMinimo) {
        return productoRepository.findByStockLessThan(stockMinimo);
    }

    /**
     * Buscar productos por texto en el nombre
     * 
     * @param texto Texto a buscar
     * @return Lista de productos
     */
    @Transactional(readOnly = true)
    public List<Producto> buscarPorTexto(String texto) {
        return productoRepository.findByNombreContainingIgnoreCase(texto);
    }
}
