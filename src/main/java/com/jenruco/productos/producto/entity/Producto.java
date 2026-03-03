package com.jenruco.productos.producto.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "productos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
	private String nombre;

    @Column(nullable = false)
	private BigDecimal precio;

    @Column(nullable = false)
	private BigDecimal stock;

	private Boolean activo;

    @Column(name = "fecha_creacion", nullable = false, length = 100)
	private LocalDateTime fechaCreacion;

    @PrePersist
    protected void onCreate() {
        if(fechaCreacion == null) {
            fechaCreacion = LocalDateTime.now();
        }
        if(activo == null) {
            activo = true;
        }
    }
}
