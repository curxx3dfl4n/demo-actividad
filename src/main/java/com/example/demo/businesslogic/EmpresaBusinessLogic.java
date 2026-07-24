package com.example.demo.bussineslogic;

import com.example.demo.models.Empresa;
import com.example.demo.persistence.EmpresaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmpresaBusinessLogic {

    @Autowired
    private EmpresaRepository repository;

    /**
     * Guarda una nueva empresa.
     */
    public String guardarEmpresa(Empresa empresa, int usuarioId, String lang) {
        empresa.setUsuarioId(usuarioId);
        String validacion = validar(empresa, lang);
        if (validacion != null) return validacion;
        boolean guardado = repository.guardarEmpresa(empresa);
        return guardado ? "Empresa guardada correctamente" : "Error al guardar la empresa";
    }

    /**
     * Busca una empresa por ID.
     */
    public Empresa consultarPorId(int id) {
        return repository.consultarPorId(id);
    }

    /**
     * Lista todas las empresas.
     */
    public List<Empresa> consultarTodas() {
        return repository.consultarTodos();
    }

    /**
     * Lista las empresas de un usuario específico.
     * Método NUEVO para el panel.
     */
    public List<Empresa> consultarPorUsuario(int usuarioId) {
        return repository.consultarPorUsuario(usuarioId);
    }

    /**
     * Actualiza una empresa.
     */
    public String actualizarEmpresa(Empresa empresa, String lang) {
        if (empresa.getId() <= 0) return "ID inválido para actualizar";
        String validacion = validar(empresa, lang);
        if (validacion != null) return validacion;
        boolean actualizado = repository.actualizarEmpresa(empresa);
        return actualizado ? "Empresa actualizada correctamente" : "Error al actualizar la empresa";
    }

    /**
     * Elimina una empresa por ID.
     */
    public String eliminarEmpresa(int id, String lang) {
        if (id <= 0) return "ID inválido para eliminar";
        boolean eliminado = repository.eliminarEmpresa(id);
        return eliminado ? "Empresa eliminada correctamente" : "Error al eliminar la empresa (no se encontró)";
    }

    /**
     * Validación de campos obligatorios.
     */
    private String validar(Empresa empresa, String lang) {
        if (empresa.getNombreEmpresa() == null || empresa.getNombreEmpresa().trim().isEmpty())
            return "El nombre de la empresa es obligatorio";
        if (empresa.getDireccion() == null || empresa.getDireccion().trim().isEmpty())
            return "La dirección es obligatoria";
        if (empresa.getTelefonoContacto() == null || empresa.getTelefonoContacto().trim().isEmpty())
            return "El teléfono de contacto es obligatorio";
        if (empresa.getIndustria() == null || empresa.getIndustria().trim().isEmpty())
            return "La industria es obligatoria";
        if (empresa.getRangoEmpleados() == null || empresa.getRangoEmpleados().trim().isEmpty())
            return "El rango de empleados es obligatorio";
        if (empresa.getClasificacionEmpresa() == null || empresa.getClasificacionEmpresa().trim().isEmpty())
            return "La clasificación de empresa es obligatoria";
        if (empresa.getTipoEntidad() == null || empresa.getTipoEntidad().trim().isEmpty())
            return "El tipo de entidad es obligatorio";
        return null;
    }
}