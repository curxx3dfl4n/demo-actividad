package com.example.demo.businesslogic;

import com.example.demo.models.Usuario;
import com.example.demo.models.UsuarioSesion;
import com.example.demo.persistence.UsuarioRepository; // (crea este repositorio si no lo tienes, o usa el que tengas)
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UsuarioBusinessLogic {

    @Autowired
    private UsuarioRepository usuarioRepository;

    public UsuarioSesion registrarUsuario(String nombre, String correo, String password) {
        validarDatosRegistro(nombre, correo, password);
        String correoNormalizado = correo.trim().toLowerCase();

        if (usuarioRepository.existeCorreo(correoNormalizado)) {
            throw new IllegalArgumentException("Ese correo ya está registrado");
        }

        Usuario usuario = new Usuario();
        usuario.setNombreCompleto(nombre.trim());
        usuario.setCorreo(correoNormalizado);
        usuario.setPasswordHash(password.trim()); // En producción: encriptar
        usuario.setRol("empresa"); // Fijamos el rol como empresa
        usuario.setTelefono(null);
        usuario.setEstado("activo");

        usuarioRepository.guardar(usuario);
        return convertirAUsuarioSesion(usuario);
    }

    public UsuarioSesion validarLogin(String correo, String password) {
        if (correo == null || correo.trim().isEmpty()) {
            throw new IllegalArgumentException("El correo es obligatorio");
        }
        if (password == null || password.trim().isEmpty()) {
            throw new IllegalArgumentException("La contraseña es obligatoria");
        }

        String correoNormalizado = correo.trim().toLowerCase();
        Usuario usuario = usuarioRepository.findByCorreo(correoNormalizado)
                .orElseThrow(() -> new IllegalArgumentException("Correo o contraseña incorrectos"));

        if (!usuario.getPasswordHash().equals(password.trim())) {
            throw new IllegalArgumentException("Correo o contraseña incorrectos");
        }

        return convertirAUsuarioSesion(usuario);
    }

    private void validarDatosRegistro(String nombre, String correo, String password) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre es obligatorio");
        }
        if (correo == null || correo.trim().isEmpty()) {
            throw new IllegalArgumentException("El correo es obligatorio");
        }
        if (!correo.contains("@") || !correo.contains(".")) {
            throw new IllegalArgumentException("El correo no tiene un formato válido");
        }
        if (password == null || password.trim().isEmpty()) {
            throw new IllegalArgumentException("La contraseña es obligatoria");
        }
        if (password.trim().length() < 4) {
            throw new IllegalArgumentException("La contraseña debe tener mínimo 4 caracteres");
        }
    }

    private UsuarioSesion convertirAUsuarioSesion(Usuario usuario) {
        return new UsuarioSesion(
                usuario.getId(),
                usuario.getNombreCompleto(),
                usuario.getCorreo(),
                usuario.getRol()
        );
    }
}