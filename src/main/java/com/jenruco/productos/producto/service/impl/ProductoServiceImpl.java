package com.jenruco.productos.producto.service.impl;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.jenruco.productos.producto.dto.ProductoReqDto;
import com.jenruco.productos.producto.dto.ProductoResDto;
import com.jenruco.productos.producto.entity.Producto;
import com.jenruco.productos.producto.repository.ProductoRepository;
import com.jenruco.productos.producto.service.ProductoService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductoServiceImpl implements ProductoService {
    
    private final ProductoRepository productoRepository;
    private final ModelMapper modelMapper;

    /**
     * Método que obtiene todos los productos
     *
     * @return {@link List} de {@link ProductoResDto} los productos
     *
     * @author Henry Pérez
     * @version 1.0
     * @since 03-03-2026
     * 
     */
    @Override
    public List<ProductoResDto> getProductos() {
        List<Producto> listaUsuarios = productoRepository.findByActivoTrue();
        List<ProductoResDto> listaRes = listaUsuarios.stream()
                                    .map(usuario -> modelMapper.map(usuario, ProductoResDto.class))
                                    .toList();
        return listaRes;                                
    }

    /**
     * Método que crea un nuevo producto
     *
     * @param req {@link ProductoReqDto} con los datos del producto a crear
     * @return {@link ProductoResDto} el producto creado
     *
     * @author Henry Pérez
     * @version 1.0
     * @since 03-03-2026
     * 
     */
    @Override
    @Transactional
    public ProductoResDto crearProducto(ProductoReqDto req) {
        Producto producto = new Producto(); 
        producto.setNombre(req.getNombre());
        producto.setPrecio(req.getPrecio());
        producto.setStock(req.getStock());

        Producto prodGuardado = productoRepository.save(producto);

        return modelMapper.map(prodGuardado, ProductoResDto.class);
    }

    /**
     * Método que edita un producto existente
     *
     * @param id  {@link Long} identificador del producto a editar
     * @param req {@link ProductoReqDto} con los nuevos datos del producto
     * @return {@link ProductoResDto} el producto actualizado
     *
     * @author Henry Pérez
     * @version 1.0
     * @since 03-03-2026
     * 
     */
    @Override
    @Transactional
    public ProductoResDto editarProducto(Long id, ProductoReqDto req) {
        Producto producto = productoRepository.findById(id).orElseThrow(
            () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Producto no encontrado")
        );

        producto.setNombre(req.getNombre());
        producto.setPrecio(req.getPrecio());
        producto.setStock(req.getStock());

        Producto prodGuardado = productoRepository.save(producto);

        return modelMapper.map(prodGuardado, ProductoResDto.class);
    }

    /**
     * Método que elimina un producto existente
     *
     * @param id {@link Long} identificador del producto a eliminar
     * @return {@link ProductoResDto} el producto eliminado
     *
     * @author Henry Pérez
     * @version 1.0
     * @since 03-03-2026
     * 
     */
    @Override
    @Transactional
    public ProductoResDto eliminarProducto(Long id) {
        Producto producto = productoRepository.findById(id).orElseThrow(
            () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Producto no encontrado")
        );
        
        producto.setActivo(false);

        Producto prodGuardado = productoRepository.save(producto);

        return modelMapper.map(prodGuardado, ProductoResDto.class);
    }
}
