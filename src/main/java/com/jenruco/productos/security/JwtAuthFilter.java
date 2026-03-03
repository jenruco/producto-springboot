package com.jenruco.productos.security;

import java.io.IOException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class JwtAuthFilter extends OncePerRequestFilter {
    private final JwtService jwtService;
    private static final Logger log = LoggerFactory.getLogger(JwtAuthFilter.class);

    /**
     * Excluye el endpoint de login del filtro JWT para permitir autenticación sin token.
     *
     * @param request {@link HttpServletRequest} solicitud HTTP entrante
     * @return {@code true} si la ruta es {@code /api/usuarios/login}, {@code false} en caso contrario
     *
     * @author Henry Pérez
     * @version 1.0
     * @since 03-03-2026
     */
    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) throws ServletException {
        String path = request.getServletPath();
        return path.equals("/api/usuarios/login");
    }

    /**
     * Intercepta cada solicitud HTTP para validar el token JWT del header {@code Authorization}.
     * Si el token es válido, registra la autenticación en el {@link SecurityContextHolder}.
     *
     * @param request     {@link HttpServletRequest} solicitud HTTP entrante
     * @param response    {@link HttpServletResponse} respuesta HTTP
     * @param filterChain {@link FilterChain} cadena de filtros a continuar
     * @throws ServletException si ocurre un error en el filtro
     * @throws IOException      si ocurre un error de entrada/salida
     *
     * @author Henry Pérez
     * @version 1.0
     * @since 03-03-2026
     */
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
        throws ServletException, IOException {
            try {
                String token = extracTokenFromReq(request);
                if(token == null || token.equals("")) {
                    throw new Exception("token ausente");
                }

                if(!jwtService.isValidToken(token)) {
                    throw new Exception("ocurrió un error al validar el token");
                }

                String email = jwtService.getEmail(token);

                UsernamePasswordAuthenticationToken auth = new UsernamePasswordAuthenticationToken(email, null, null);

                SecurityContextHolder.getContext().setAuthentication(auth);
            } catch (Exception e) {
                log.error("Error procesando token jwt", e);
            }

            filterChain.doFilter(request, response);
    }

    /**
     * Extrae el token JWT del header {@code Authorization} removiendo el prefijo {@code Bearer }.
     *
     * @param request {@link HttpServletRequest} solicitud HTTP entrante
     * @return {@link String} token JWT, o {@code null} si el header está ausente o mal formado
     *
     * @author Henry Pérez
     * @version 1.0
     * @since 03-03-2026
     */
    private String extracTokenFromReq(HttpServletRequest request) {
        String header = request.getHeader("Authorization");
        if(header != null && header.startsWith("Bearer ")) {
            return header.substring(7); //quita bearer
        }
        return null;
    }


}
