package com.jenruco.productos.usuarios.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jenruco.productos.usuarios.dto.LoginReq;
import com.jenruco.productos.usuarios.dto.LoginRes;
import com.jenruco.productos.usuarios.dto.UsuarioReqDto;
import com.jenruco.productos.usuarios.dto.UsuarioResDto;
import com.jenruco.productos.usuarios.service.UsuarioService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;

    /**
     * Método que obtiene todos los usuarios
     * 
     * @return {@link ResponseEntity} con {@link List} de {@link UsuarioResDto} los usuarios
     * 
     * @author Henry Pérez
     * @version 1.0
     * @since 03-03-2026
     * 
     */
    @GetMapping
    public ResponseEntity<List<UsuarioResDto>> getUsuarios() {
        List<UsuarioResDto> listaUsuarios = usuarioService.getUsuarios();
        return ResponseEntity.ok(listaUsuarios);
    }
    
    /**
     * Método que crea un nuevo usuario
     *
     * @param usuarioReq {@link UsuarioReqDto} con los datos del usuario a crear
     * @return {@link ResponseEntity} con {@link UsuarioResDto} el usuario creado
     *
     * @author Henry Pérez
     * @version 1.0
     * @since 03-03-2026
     * 
     */
    @PostMapping
    public ResponseEntity<UsuarioResDto> creaUsuario(@RequestBody UsuarioReqDto usuarioReq) {
        UsuarioResDto usuarioRes = usuarioService.postUsuario(usuarioReq);
        return ResponseEntity.ok(usuarioRes);
    }

    /**
     * Método que autentica un usuario y retorna un token JWT
     *
     * @param loginReq {@link LoginReq} con las credenciales del usuario (usuario y contraseña)
     * @return {@link ResponseEntity} con {@link LoginRes} que contiene el token JWT generado
     *
     * @author Henry Pérez
     * @version 1.0
     * @since 03-03-2026
     */
    @PostMapping("/login")
    public ResponseEntity<LoginRes> login(@RequestBody LoginReq loginReq) {
        LoginRes login = usuarioService.login(loginReq);
        return ResponseEntity.ok(login);
    }
}
