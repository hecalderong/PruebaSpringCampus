package com.campuslands.springbootdemo.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Entidad Categoria que representa una categoría de productos
 * Contiene todos los tipos de datos requeridos: String, Double, Integer, DateTime
 * 
 * @author Campus Lands
 */
@Entity
@Table(name = "categorias")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Categoria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Nombre de la categoría (String)
     */
    @NotBlank(message = "El nombre no puede estar vacío")
    @Size(min = 3, max = 100, message = "El nombre debe tener entre 3 y 100 caracteres")
    @Column(nullable = false, length = 100)
    private String nombre;

    /**
     * Descripción de la categoría (String)
     */
    @Column(length = 500)
    private String descripcion;

    /**
     * Presupuesto asignado a la categoría (Double)
     */
    @NotNull(message = "El presupuesto no puede ser nulo")
    @Positive(message = "El presupuesto debe ser positivo")
    @Column(nullable = false)
    private Double presupuesto;

    /**
     * Cantidad de productos en esta categoría (Integer)
     */
    @Min(value = 0, message = "La cantidad de productos no puede ser negativa")
    @Column(name = "cantidad_productos")
    private Integer cantidadProductos = 0;

    /**
     * Fecha de creación de la categoría (DateTime)
     */
    @Column(name = "fecha_creacion", nullable = false, updatable = false)
    private LocalDateTime fechaCreacion;

    /**
     * Relación OneToMany con Producto
     * Una categoría puede tener múltiples productos
     */
    @OneToMany(mappedBy = "categoria", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private List<Producto> productos = new ArrayList<>();

    /**
     * Método ejecutado antes de persistir la entidad
     * Establece la fecha de creación automáticamente
     */
    @PrePersist
    protected void onCreate() {
        fechaCreacion = LocalDateTime.now();
        if (cantidadProductos == null) {
            cantidadProductos = 0;
        }
    }

    /**
     * Método auxiliar para agregar un producto a la categoría
     * Mantiene la sincronización bidireccional
     */
    public void addProducto(Producto producto) {
        productos.add(producto);
        producto.setCategoria(this);
        this.cantidadProductos = productos.size();
    }

    /**
     * Método auxiliar para remover un producto de la categoría
     * Mantiene la sincronización bidireccional
     */
    public void removeProducto(Producto producto) {
        productos.remove(producto);
        producto.setCategoria(null);
        this.cantidadProductos = productos.size();
    }
}
