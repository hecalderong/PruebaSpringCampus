package com.campuslands.springbootdemo.repository;

import com.campuslands.springbootdemo.entity.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repositorio para gestionar las operaciones de base de datos de Categoria
 * Incluye consultas personalizadas por campos diferentes al ID
 * 
 * @author Campus Lands
 */
@Repository
public interface CategoriaRepository extends JpaRepository<Categoria, Long> {

    /**
     * Consulta personalizada 1: Buscar categoría por nombre (campo diferente al ID)
     * 
     * @param nombre Nombre de la categoría a buscar
     * @return Optional con la categoría si existe
     */
    Optional<Categoria> findByNombre(String nombre);

    /**
     * Consulta personalizada 2: Buscar categorías con presupuesto mayor a un valor (campo diferente al ID)
     * 
     * @param presupuesto Valor mínimo de presupuesto
     * @return Lista de categorías con presupuesto mayor al especificado
     */
    @Query("SELECT c FROM Categoria c WHERE c.presupuesto > :presupuesto ORDER BY c.presupuesto DESC")
    List<Categoria> findByPresupuestoGreaterThan(@Param("presupuesto") Double presupuesto);

    /**
     * Consulta adicional: Buscar categorías por cantidad de productos
     * 
     * @param cantidad Cantidad de productos
     * @return Lista de categorías con la cantidad especificada
     */
    List<Categoria> findByCantidadProductos(Integer cantidad);

    /**
     * Consulta adicional: Verificar si existe una categoría con el nombre dado
     * 
     * @param nombre Nombre a verificar
     * @return true si existe, false en caso contrario
     */
    boolean existsByNombre(String nombre);
}
