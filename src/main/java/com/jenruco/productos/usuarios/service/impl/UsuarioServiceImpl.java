package com.jenruco.productos.usuarios.service.impl;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.jenruco.productos.rol.entity.Rol;
import com.jenruco.productos.rol.repository.RolRepository;
import com.jenruco.productos.security.JwtService;
import com.jenruco.productos.usuarios.dto.LoginReq;
import com.jenruco.productos.usuarios.dto.LoginRes;
import com.jenruco.productos.usuarios.dto.UsuarioReqDto;
import com.jenruco.productos.usuarios.dto.UsuarioResDto;
import com.jenruco.productos.usuarios.entity.Usuario;
import com.jenruco.productos.usuarios.repository.UsuarioRepository;
import com.jenruco.productos.usuarios.service.UsuarioService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class UsuarioServiceImpl implements UsuarioService {

    
    private final UsuarioRepository usuarioRepository;
    private final RolRepository rolRepository;
    private final ModelMapper modelMapper;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    /**
     * Método que obtiene todos los usuarios
     * 
     * @return {@link List} de {@link UsuarioResDto} los usuarios
     * 
     * @author Henry Pérez
     * @version 1.0
     * @since 03-03-2026
     * 
     */
    @Override
    public List<UsuarioResDto> getUsuarios() {
        List<Usuario> listaUsuarios = usuarioRepository.findAll();
        List<UsuarioResDto> listaRes = listaUsuarios.stream()
                                    .map(usuario -> modelMapper.map(usuario, UsuarioResDto.class))
                                    .toList();
        return listaRes;                                
    }

    /**
     * Método que crea un nuevo usuario
     *
     * @param usuarioReq {@link UsuarioReqDto} con los datos del usuario a crear
     * @return {@link UsuarioResDto} el usuario creado
     *
     * @author Henry Pérez
     * @version 1.0
     * @since 03-03-2026
     */
    @Override
    @Transactional
    public UsuarioResDto postUsuario(UsuarioReqDto usuarioReq) {
        Usuario usuario = modelMapper.map(usuarioReq, Usuario.class);
        if(usuario.getPassword() != null) {
            String passCod = passwordEncoder.encode(usuario.getPassword());
            usuario.setPassword(passCod);
        }
        Usuario usuarioGuardado = usuarioRepository.save(usuario);
        return modelMapper.map(usuarioGuardado, UsuarioResDto.class);
    }

    /**
     * Método que autentica un usuario y retorna un token JWT
     *
     * @param loginReq {@link LoginReq} con las credenciales del usuario (usuario y contraseña)
     * @return {@link LoginRes} que contiene el token JWT generado
     *
     * @author Henry Pérez
     * @version 1.0
     * @since 03-03-2026
     */
    @Override
    public LoginRes login(LoginReq loginReq) {

        Usuario usuario = usuarioRepository.findByEmail(loginReq.getEmail()).orElseThrow(
                    () -> new ResponseStatusException(HttpStatus.NOT_FOUND ,"No se encontró el usuario con el mail ingresado")
        );

        Rol rol = rolRepository.findById(usuario.getRolId().longValue()).orElseThrow(
            () -> new ResponseStatusException(HttpStatus.NOT_FOUND ,"No se encontró el rol")
        );

        if(!passwordEncoder.matches(loginReq.getPassword(), usuario.getPassword())) {
            new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Email o contraseña incorrecta");
        }

        String token = jwtService.generateToken(loginReq);

        return new LoginRes(token, usuario.getId(), rol.getNombre(), usuario.getNombre());
        
    }
}
