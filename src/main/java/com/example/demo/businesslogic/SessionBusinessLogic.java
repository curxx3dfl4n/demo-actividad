package com.example.demo.bussineslogic;

import com.example.demo.models.UsuarioSesion;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Service;

@Service
public class SessionBusinessLogic {

    private static final String USUARIO_SESION = "usuarioSesion";
    private static final int TIEMPO_SESION_SEGUNDOS = 1800;

    public void iniciarSesion(HttpServletRequest request, UsuarioSesion usuario) {
        HttpSession session = request.getSession(true);
        session.setMaxInactiveInterval(TIEMPO_SESION_SEGUNDOS);
        session.setAttribute(USUARIO_SESION, usuario);
    }

    public UsuarioSesion obtenerUsuarioSesion(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session == null) return null;
        Object usuario = session.getAttribute(USUARIO_SESION);
        return (usuario instanceof UsuarioSesion) ? (UsuarioSesion) usuario : null;
    }

    public boolean haySesionActiva(HttpServletRequest request) {
        return obtenerUsuarioSesion(request) != null;
    }

    public void cerrarSesion(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session != null) session.invalidate();
    }
}