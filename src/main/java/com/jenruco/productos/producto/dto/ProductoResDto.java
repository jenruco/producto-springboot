package com.jenruco.productos.producto.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProductoResDto {
    private Long id;
    private String nombre;
    private BigDecimal precio;
    private BigDecimal stock;
    private Boolean activo;
    private LocalDateTime fechaCreacion;
}
