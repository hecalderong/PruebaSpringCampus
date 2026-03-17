package com.campuslands.springbootdemo.repository;

import com.campuslands.springbootdemo.entity.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repositorio para gestionar las operaciones de base de datos de Producto
 * Incluye consultas personalizadas por campos diferentes al ID
 * 
 * @author Campus Lands
 */
@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {

    /**
     * Consulta personalizada 1: Buscar producto por nombre (campo diferente al ID)
     * 
     * @param nombre Nombre del producto a buscar
     * @return Optional con el producto si existe
     */
    Optional<Producto> findByNombre(String nombre);

    /**
     * Consulta personalizada 2: Buscar productos en un rango de precio (campo diferente al ID)
     * 
     * @param precioMin Precio mínimo
     * @param precioMax Precio máximo
     * @return Lista de productos en el rango especificado
     */
    @Query("SELECT p FROM Producto p WHERE p.precio BETWEEN :precioMin AND :precioMax ORDER BY p.precio ASC")
    List<Producto> findByPrecioBetween(@Param("precioMin") Double precioMin, 
                                       @Param("precioMax") Double precioMax);

    /**
     * Consulta adicional: Buscar productos por categoría
     * 
     * @param categoriaId ID de la categoría
     * @return Lista de productos de la categoría especificada
     */
    @Query("SELECT p FROM Producto p WHERE p.categoria.id = :categoriaId")
    List<Producto> findByCategoriaId(@Param("categoriaId") Long categoriaId);

    /**
     * Consulta adicional: Buscar productos con stock bajo
     * 
     * @param stockMinimo Stock mínimo
     * @return Lista de productos con stock menor al especificado
     */
    @Query("SELECT p FROM Producto p WHERE p.stock < :stockMinimo ORDER BY p.stock ASC")
    List<Producto> findByStockLessThan(@Param("stockMinimo") Integer stockMinimo);

    /**
     * Consulta adicional: Buscar productos por nombre que contenga un texto
     * 
     * @param texto Texto a buscar
     * @return Lista de productos que contienen el texto en su nombre
     */
    List<Producto> findByNombreContainingIgnoreCase(String texto);
}
