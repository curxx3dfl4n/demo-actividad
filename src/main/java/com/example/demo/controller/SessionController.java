package com.example.demo.controller;

import com.example.demo.bussineslogic.SessionBusinessLogic;
import com.example.demo.businesslogic.UsuarioBusinessLogic;
import com.example.demo.models.UsuarioSesion;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class SessionController {

    @Autowired
    private UsuarioBusinessLogic usuarioBusinessLogic;

    @Autowired
    private SessionBusinessLogic sessionBusinessLogic;

    // ─── Vistas ───

    @GetMapping("/registro")
    public String mostrarRegistro() {
        return "registro";
    }

    @PostMapping("/registro")
    public String registrarUsuario(@RequestParam String nombre,
                                   @RequestParam String correo,
                                   @RequestParam String password,
                                   HttpServletRequest request,
                                   Model model) {
        try {
            UsuarioSesion usuario = usuarioBusinessLogic.registrarUsuario(nombre, correo, password);
            sessionBusinessLogic.iniciarSesion(request, usuario);
            return "redirect:/empresas/formulario";
        } catch (IllegalArgumentException e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("nombre", nombre);
            model.addAttribute("correo", correo);
            return "registro";
        }
    }

    @GetMapping("/login")
    public String mostrarLogin() {
        return "login";
    }

    @PostMapping("/login")
    public String login(@RequestParam String correo,
                        @RequestParam String password,
                        HttpServletRequest request,
                        Model model) {
        try {
            UsuarioSesion usuario = usuarioBusinessLogic.validarLogin(correo, password);
            sessionBusinessLogic.iniciarSesion(request, usuario);
            return "redirect:/empresas/formulario";
        } catch (IllegalArgumentException e) {
            model.addAttribute("error", e.getMessage());
            return "login";
        }
    }

    @GetMapping("/logout")
    public String logout(HttpServletRequest request) {
        sessionBusinessLogic.cerrarSesion(request);
        return "redirect:/login?logout";
    }

    @GetMapping("/panel")
    public String mostrarPanel(HttpServletRequest request, Model model) {
        UsuarioSesion usuario = sessionBusinessLogic.obtenerUsuarioSesion(request);
        if (usuario == null) {
            return "redirect:/login";
        }
        model.addAttribute("usuario", usuario);
        return "panel";
    }

    // ─── Endpoints JSON ───

    /**
     * Devuelve el perfil del usuario autenticado en formato JSON.
     * Endpoint para el botón "Ver mi perfil (JSON)".
     */
    @ResponseBody
    @GetMapping("/perfil/json")
    public ResponseEntity<?> obtenerPerfilJson(HttpServletRequest request) {
        UsuarioSesion usuario = sessionBusinessLogic.obtenerUsuarioSesion(request);
        if (usuario == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Debes iniciar sesión");
        }
        return ResponseEntity.ok(usuario);
    }

    /**
     * Devuelve la sesión actual en JSON (útil para depuración).
     */
    @ResponseBody
    @GetMapping("/session/actual")
    public ResponseEntity<?> obtenerSesionActual(HttpServletRequest request) {
        UsuarioSesion usuario = sessionBusinessLogic.obtenerUsuarioSesion(request);
        if (usuario == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("No hay sesión activa");
        }
        return ResponseEntity.ok(usuario);
    }
}