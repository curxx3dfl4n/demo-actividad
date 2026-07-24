package com.example.demo.controller;

import com.example.demo.bussineslogic.EmpresaBusinessLogic;
import com.example.demo.bussineslogic.SessionBusinessLogic;
import com.example.demo.models.Empresa;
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
@RequestMapping("/empresas")
public class EmpresaController {

    @Autowired
    private EmpresaBusinessLogic empresaBusinessLogic;

    @Autowired
    private SessionBusinessLogic sessionBusinessLogic;

    // ─── Formulario HTML ───

    @GetMapping("/formulario")
    public String mostrarFormulario(HttpServletRequest request, Model model) {
        UsuarioSesion usuario = sessionBusinessLogic.obtenerUsuarioSesion(request);
        if (usuario == null) return "redirect:/login";
        return "empresa-form";
    }

    @PostMapping("/guardar")
    public String guardarEmpresa(@RequestParam("nombreEmpresa") String nombreEmpresa,
                                 @RequestParam("direccion") String direccion,
                                 @RequestParam("telefonoContacto") String telefonoContacto,
                                 @RequestParam("industria") String industria,
                                 @RequestParam(value = "sitioWeb", required = false) String sitioWeb,
                                 @RequestParam("rangoEmpleados") String rangoEmpleados,
                                 @RequestParam("clasificacionEmpresa") String clasificacionEmpresa,
                                 @RequestParam("tipoEntidad") String tipoEntidad,
                                 @RequestParam(value = "aceptaTerminos", defaultValue = "false") boolean aceptaTerminos,
                                 HttpServletRequest request,
                                 Model model) {
        UsuarioSesion usuario = sessionBusinessLogic.obtenerUsuarioSesion(request);
        if (usuario == null) return "redirect:/login";

        Empresa empresa = new Empresa();
        empresa.setNombreEmpresa(nombreEmpresa);
        empresa.setDireccion(direccion);
        empresa.setTelefonoContacto(telefonoContacto);
        empresa.setIndustria(industria);
        empresa.setSitioWeb(sitioWeb);
        empresa.setRangoEmpleados(rangoEmpleados);
        empresa.setClasificacionEmpresa(clasificacionEmpresa);
        empresa.setTipoEntidad(tipoEntidad);
        empresa.setAceptaTerminos(aceptaTerminos);

        try {
            String resultado = empresaBusinessLogic.guardarEmpresa(empresa, usuario.getId().intValue(), "es");
            model.addAttribute("mensaje", resultado);
        } catch (Exception e) {
            model.addAttribute("error", "Error al guardar: " + e.getMessage());
            model.addAttribute("nombreEmpresa", nombreEmpresa);
            model.addAttribute("direccion", direccion);
            model.addAttribute("telefonoContacto", telefonoContacto);
            model.addAttribute("industria", industria);
            model.addAttribute("sitioWeb", sitioWeb);
            model.addAttribute("rangoEmpleados", rangoEmpleados);
            model.addAttribute("clasificacionEmpresa", clasificacionEmpresa);
            model.addAttribute("tipoEntidad", tipoEntidad);
            model.addAttribute("aceptaTerminos", aceptaTerminos);
        }
        return "empresa-form";
    }

    // ─── Endpoints JSON ───

    /**
     * Obtiene todas las empresas del usuario autenticado.
     * Endpoint para el botón "Ver mis empresas (JSON)".
     */
    @ResponseBody
    @GetMapping("/mis-empresas")
    public ResponseEntity<?> obtenerMisEmpresas(HttpServletRequest request) {
        UsuarioSesion usuario = sessionBusinessLogic.obtenerUsuarioSesion(request);
        if (usuario == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Debes iniciar sesión");
        }
        List<Empresa> misEmpresas = empresaBusinessLogic.consultarPorUsuario(usuario.getId().intValue());
        return ResponseEntity.ok(misEmpresas);
    }

    /**
     * Obtiene una empresa por ID (JSON).
     */
    @ResponseBody
    @GetMapping("/consultar/{id}")
    public ResponseEntity<?> consultarPorId(@PathVariable int id, HttpServletRequest request) {
        UsuarioSesion usuario = sessionBusinessLogic.obtenerUsuarioSesion(request);
        if (usuario == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Debes iniciar sesión");
        }
        Empresa empresa = empresaBusinessLogic.consultarPorId(id);
        if (empresa == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No se encontró la empresa");
        }
        return ResponseEntity.ok(empresa);
    }

    /**
     * Obtiene todas las empresas (JSON).
     */
    @ResponseBody
    @GetMapping("/consultarTodos")
    public ResponseEntity<?> consultarTodos(HttpServletRequest request) {
        UsuarioSesion usuario = sessionBusinessLogic.obtenerUsuarioSesion(request);
        if (usuario == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Debes iniciar sesión");
        }
        List<Empresa> lista = empresaBusinessLogic.consultarTodas();
        return ResponseEntity.ok(lista);
    }

    /**
     * Actualiza una empresa (JSON).
     */
    @ResponseBody
    @PutMapping("/actualizar")
    public ResponseEntity<String> actualizarEmpresa(@RequestParam("id") int id,
                                                    @RequestParam("nombreEmpresa") String nombreEmpresa,
                                                    @RequestParam("direccion") String direccion,
                                                    @RequestParam("telefonoContacto") String telefonoContacto,
                                                    @RequestParam("industria") String industria,
                                                    @RequestParam(value = "sitioWeb", required = false) String sitioWeb,
                                                    @RequestParam("rangoEmpleados") String rangoEmpleados,
                                                    @RequestParam("clasificacionEmpresa") String clasificacionEmpresa,
                                                    @RequestParam("tipoEntidad") String tipoEntidad,
                                                    @RequestParam(value = "aceptaTerminos", defaultValue = "false") boolean aceptaTerminos,
                                                    @RequestHeader(value = "lang", defaultValue = "es") String lang,
                                                    HttpServletRequest request) {
        UsuarioSesion usuario = sessionBusinessLogic.obtenerUsuarioSesion(request);
        if (usuario == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Debes iniciar sesión");
        }
        Empresa empresa = new Empresa();
        empresa.setId(id);
        empresa.setNombreEmpresa(nombreEmpresa);
        empresa.setDireccion(direccion);
        empresa.setTelefonoContacto(telefonoContacto);
        empresa.setIndustria(industria);
        empresa.setSitioWeb(sitioWeb);
        empresa.setRangoEmpleados(rangoEmpleados);
        empresa.setClasificacionEmpresa(clasificacionEmpresa);
        empresa.setTipoEntidad(tipoEntidad);
        empresa.setAceptaTerminos(aceptaTerminos);

        String mensaje = empresaBusinessLogic.actualizarEmpresa(empresa, lang);
        return ResponseEntity.ok(mensaje);
    }

    /**
     * Elimina una empresa (JSON).
     */
    @ResponseBody
    @DeleteMapping("/eliminar/{id}")
    public ResponseEntity<String> eliminarEmpresa(@PathVariable int id,
                                                  @RequestHeader(value = "lang", defaultValue = "es") String lang,
                                                  HttpServletRequest request) {
        UsuarioSesion usuario = sessionBusinessLogic.obtenerUsuarioSesion(request);
        if (usuario == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Debes iniciar sesión");
        }
        String mensaje = empresaBusinessLogic.eliminarEmpresa(id, lang);
        return ResponseEntity.ok(mensaje);
    }
}