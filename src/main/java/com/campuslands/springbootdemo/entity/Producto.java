package com.campuslands.springbootdemo.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.fasterxml.jackson.annotation.JsonBackReference;

import java.time.LocalDateTime;

/**
 * Entidad Producto que representa un producto
 * Contiene todos los tipos de datos requeridos: String, Double, Integer, DateTime
 * Relación ManyToOne con Categoria
 * 
 * @author Campus Lands
 */
@Entity
@Table(name = "productos")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Nombre del producto (String)
     */
    @NotBlank(message = "El nombre no puede estar vacío")
    @Size(min = 3, max = 150, message = "El nombre debe tener entre 3 y 150 caracteres")
    @Column(nullable = false, length = 150)
    private String nombre;

    /**
     * Precio del producto (Double)
     */
    @NotNull(message = "El precio no puede ser nulo")
    @Positive(message = "El precio debe ser positivo")
    @Column(nullable = false)
    private Double precio;

    /**
     * Stock disponible del producto (Integer)
     */
    @NotNull(message = "El stock no puede ser nulo")
    @Min(value = 0, message = "El stock no puede ser negativo")
    @Column(nullable = false)
    private Integer stock;

    /**
     * Fecha de creación del producto (DateTime)
     */
    @Column(name = "fecha_creacion", nullable = false, updatable = false)
    private LocalDateTime fechaCreacion;

    /**
     * Relación ManyToOne con Categoria
     * Muchos productos pertenecen a una categoría
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "categoria_id", nullable = false)
    @NotNull(message = "El producto debe tener una categoría")
    @JsonBackReference
    private Categoria categoria;

    /**
     * Método ejecutado antes de persistir la entidad
     * Establece la fecha de creación automáticamente
     */
    @PrePersist
    protected void onCreate() {
        fechaCreacion = LocalDateTime.now();
    }
}
