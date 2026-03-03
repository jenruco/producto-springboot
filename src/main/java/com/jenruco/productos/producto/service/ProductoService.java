package com.jenruco.productos.producto.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.jenruco.productos.producto.dto.ProductoReqDto;
import com.jenruco.productos.producto.dto.ProductoResDto;

public interface ProductoService {
    List<ProductoResDto> getProductos();
    ProductoResDto crearProducto(ProductoReqDto req);
    ProductoResDto editarProducto(Long id, ProductoReqDto req);
    ProductoResDto eliminarProducto(Long id);
}
