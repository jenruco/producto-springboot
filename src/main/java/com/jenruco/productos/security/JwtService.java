package com.jenruco.productos.security;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import javax.crypto.SecretKey;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.jenruco.productos.usuarios.dto.LoginReq;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtService {

    @Value("${app.jwt.secret}")
    private String jwtSecret;

    @Value("${app.jwt.expiration}")
    private Long jwtExpiration;

    private static final Logger log = LoggerFactory.getLogger(JwtService.class);

    /**
     * Genera un token JWT firmado con el email y rol del usuario.
     *
     * @param loginReq {@link LoginReq} credenciales del usuario autenticado
     * @return {@link String} token JWT generado
     *
     * @author Henry Pérez
     * @version 1.0
     * @since 03-03-2026
     * 
     */
    public String generateToken(LoginReq loginReq) {
        Map<String, Object> claims = new HashMap<>();
        claims.put("rol", loginReq.getRol());

        Date now = new Date();
        Date expirationDate = new Date(now.getTime() + jwtExpiration);

        SecretKey key = Keys.hmacShaKeyFor(jwtSecret.getBytes());

        return Jwts.builder()
                .setClaims(claims)
                .setSubject(loginReq.getEmail())
                .setIssuedAt(now)
                .setExpiration(expirationDate)
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
    }

    /**
     * Extrae el email del subject contenido en el token JWT.
     *
     * @param token {@link String} token JWT
     * @return {@link String} email del usuario
     *
     * @author Henry Pérez
     * @version 1.0
     * @since 03-03-2026
     * 
     */
    public String getEmail(String token) {
        return extractAllClaims(token).getSubject();
    }

    /**
     * Verifica si el token JWT es válido y no ha expirado.
     *
     * @param token {@link String} token JWT a validar
     * @return {@code true} si el token es válido, {@code false} en caso contrario
     *
     * @author Henry Pérez
     * @version 1.0
     * @since 03-03-2026
     * 
     */
    public boolean isValidToken(String token) {
        try {
            extractAllClaims(token);
            return true;
        } catch (Exception e) {
            log.error("Error al validar el token {}", e);
            return false;
        }
    }

    /**
     * Extrae todos los claims del token JWT usando la clave secreta configurada.
     *
     * @param token {@link String} token JWT
     * @return {@link Claims} claims contenidos en el token
     *
     * @author Henry Pérez
     * @version 1.0
     * @since 03-03-2026
     * 
     */
    private Claims extractAllClaims(String token) {
        SecretKey key = Keys.hmacShaKeyFor(jwtSecret.getBytes());

        return Jwts.parser()
                .verifyWith(key)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }
}
