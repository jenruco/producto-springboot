package com.jenruco.productos.producto.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jenruco.productos.producto.dto.ProductoReqDto;
import com.jenruco.productos.producto.dto.ProductoResDto;
import com.jenruco.productos.producto.service.ProductoService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/productos")
public class ProductoController {
    
    private final ProductoService productoService;
    
    /**
     * Método que obtiene todos los productos
     *
     * @return {@link ResponseEntity} con {@link List} de {@link ProductoResDto} los productos
     *
     * @author Henry Pérez
     * @version 1.0
     * @since 03-03-2026
     * 
     */
    @GetMapping
    public ResponseEntity<List<ProductoResDto>> getProductos() {
        List<ProductoResDto> listaProds = productoService.getProductos();
        return ResponseEntity.ok(listaProds);
    }

    /**
     * Método que crea un nuevo producto
     *
     * @param req {@link ProductoReqDto} con los datos del producto a crear
     * @return {@link ResponseEntity} con {@link ProductoResDto} el producto creado
     *
     * @author Henry Pérez
     * @version 1.0
     * @since 03-03-2026
     * 
     */
    @PostMapping
    public ResponseEntity<ProductoResDto> crearProducto(@RequestBody ProductoReqDto req) {
        ProductoResDto producto = productoService.crearProducto(req);
        return ResponseEntity.ok(producto);
    }

    /**
     * Método que edita un producto existente
     *
     * @param id  {@link Long} identificador del producto a editar
     * @param req {@link ProductoReqDto} con los nuevos datos del producto
     * @return {@link ResponseEntity} con {@link ProductoResDto} el producto actualizado
     *
     * @author Henry Pérez
     * @version 1.0
     * @since 03-03-2026
     * 
     */
    @PutMapping("/{id}")
    public ResponseEntity<ProductoResDto> editarProducto(@PathVariable Long id, @RequestBody ProductoReqDto req) {
        ProductoResDto producto = productoService.editarProducto(id, req);
        return ResponseEntity.ok(producto);
    }

    /**
     * Método que elimina un producto existente haciendo soft delete
     *
     * @param id {@link Long} identificador del producto a eliminar
     * @return {@link ResponseEntity} con {@link ProductoResDto} el producto eliminado
     *
     * @author Henry Pérez
     * @version 1.0
     * @since 03-03-2026
     * 
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<ProductoResDto> eliminarProducto(@PathVariable Long id) {
        ProductoResDto producto = productoService.eliminarProducto(id);
        return ResponseEntity.ok(producto);
    }
}
