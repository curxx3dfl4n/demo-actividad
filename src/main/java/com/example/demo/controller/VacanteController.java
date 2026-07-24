package com.example.demo.controller;

import com.example.demo.bussineslogic.EmpresaBusinessLogic;
import com.example.demo.bussineslogic.SessionBusinessLogic;
import com.example.demo.businesslogic.VacanteBusinessLogic;
import com.example.demo.models.Empresa;
import com.example.demo.models.Vacante;
import com.example.demo.models.UsuarioSesion;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/vacantes")
public class VacanteController {

    @Autowired
    private VacanteBusinessLogic vacanteBusinessLogic;

    @Autowired
    private EmpresaBusinessLogic empresaBusinessLogic;

    @Autowired
    private SessionBusinessLogic sessionBusinessLogic;

    // ─── Formulario HTML ───

    @GetMapping("/formulario")
    public String mostrarFormulario(HttpServletRequest request, Model model) {
        UsuarioSesion usuario = sessionBusinessLogic.obtenerUsuarioSesion(request);
        if (usuario == null) return "redirect:/login";

        // Obtener las empresas del usuario para que seleccione una
        List<Empresa> empresas = empresaBusinessLogic.consultarPorUsuario(usuario.getId().intValue());
        model.addAttribute("empresas", empresas);
        model.addAttribute("usuario", usuario);
        return "vacante-form";
    }

    @PostMapping("/guardar")
    public String guardarVacante(@RequestParam(value = "id", required = false) Integer id,
                                 @RequestParam("empresaId") int empresaId,
                                 @RequestParam("titulo") String titulo,
                                 @RequestParam("descripcion") String descripcion,
                                 @RequestParam("ubicacion") String ubicacion,
                                 @RequestParam("salario") String salario,
                                 @RequestParam("tipoContrato") String tipoContrato,
                                 @RequestParam(value = "estado", defaultValue = "abierta") String estado,
                                 HttpServletRequest request,
                                 Model model) {
        UsuarioSesion usuario = sessionBusinessLogic.obtenerUsuarioSesion(request);
        if (usuario == null) return "redirect:/login";

        Vacante vacante = new Vacante();
        if (id != null && id > 0) {
            vacante.setId(id);
        }
        vacante.setEmpresaId(empresaId);
        vacante.setTitulo(titulo);
        vacante.setDescripcion(descripcion);
        vacante.setUbicacion(ubicacion);
        vacante.setSalario(salario);
        vacante.setTipoContrato(tipoContrato);
        vacante.setEstado(estado);

        try {
            String resultado;
            if (id != null && id > 0) {
                resultado = vacanteBusinessLogic.actualizarVacante(vacante);
            } else {
                resultado = vacanteBusinessLogic.guardarVacante(vacante);
            }
            model.addAttribute("mensaje", resultado);
        } catch (Exception e) {
            model.addAttribute("error", "Error al guardar la vacante: " + e.getMessage());
            model.addAttribute("vacante", vacante);
        }

        // Volver a cargar las empresas para el selector
        List<Empresa> empresas = empresaBusinessLogic.consultarPorUsuario(usuario.getId().intValue());
        model.addAttribute("empresas", empresas);
        model.addAttribute("usuario", usuario);

        return "vacante-form";
    }

    // ─── Endpoints JSON ───

    /**
     * Obtiene todas las vacantes de las empresas del usuario autenticado.
     */
    @ResponseBody
    @GetMapping("/mis-vacantes")
    public ResponseEntity<?> obtenerMisVacantes(HttpServletRequest request) {
        UsuarioSesion usuario = sessionBusinessLogic.obtenerUsuarioSesion(request);
        if (usuario == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Debes iniciar sesión");
        }
        List<Vacante> misVacantes = vacanteBusinessLogic.consultarPorUsuario(usuario.getId().intValue());
        return ResponseEntity.ok(misVacantes);
    }

    /**
     * Obtiene una vacante por ID.
     */
    @ResponseBody
    @GetMapping("/consultar/{id}")
    public ResponseEntity<?> consultarPorId(@PathVariable int id, HttpServletRequest request) {
        UsuarioSesion usuario = sessionBusinessLogic.obtenerUsuarioSesion(request);
        if (usuario == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Debes iniciar sesión");
        }
        Vacante vacante = vacanteBusinessLogic.consultarPorId(id);
        if (vacante == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No se encontró la vacante");
        }
        return ResponseEntity.ok(vacante);
    }

    /**
     * Actualiza una vacante (JSON).
     */
    @ResponseBody
    @PutMapping("/actualizar")
    public ResponseEntity<String> actualizarVacante(@RequestParam("id") int id,
                                                    @RequestParam("empresaId") int empresaId,
                                                    @RequestParam("titulo") String titulo,
                                                    @RequestParam("descripcion") String descripcion,
                                                    @RequestParam("ubicacion") String ubicacion,
                                                    @RequestParam("salario") String salario,
                                                    @RequestParam("tipoContrato") String tipoContrato,
                                                    @RequestParam("estado") String estado,
                                                    HttpServletRequest request) {
        UsuarioSesion usuario = sessionBusinessLogic.obtenerUsuarioSesion(request);
        if (usuario == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Debes iniciar sesión");
        }

        Vacante vacante = new Vacante();
        vacante.setId(id);
        vacante.setEmpresaId(empresaId);
        vacante.setTitulo(titulo);
        vacante.setDescripcion(descripcion);
        vacante.setUbicacion(ubicacion);
        vacante.setSalario(salario);
        vacante.setTipoContrato(tipoContrato);
        vacante.setEstado(estado);

        String mensaje = vacanteBusinessLogic.actualizarVacante(vacante);
        return ResponseEntity.ok(mensaje);
    }

    /**
     * Elimina una vacante.
     */
    @ResponseBody
    @DeleteMapping("/eliminar/{id}")
    public ResponseEntity<String> eliminarVacante(@PathVariable int id, HttpServletRequest request) {
        UsuarioSesion usuario = sessionBusinessLogic.obtenerUsuarioSesion(request);
        if (usuario == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Debes iniciar sesión");
        }
        String mensaje = vacanteBusinessLogic.eliminarVacante(id);
        return ResponseEntity.ok(mensaje);
    }
}
