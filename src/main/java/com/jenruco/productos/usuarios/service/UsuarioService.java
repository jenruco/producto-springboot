package com.jenruco.productos.usuarios.service;

import java.util.List;

import com.jenruco.productos.usuarios.dto.LoginReq;
import com.jenruco.productos.usuarios.dto.LoginRes;
import com.jenruco.productos.usuarios.dto.UsuarioReqDto;
import com.jenruco.productos.usuarios.dto.UsuarioResDto;

public interface UsuarioService {
    public List<UsuarioResDto> getUsuarios();
    public UsuarioResDto postUsuario(UsuarioReqDto usuarioReq);
    public LoginRes login(LoginReq loginReq);
}
