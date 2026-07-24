package com.example.demo.businesslogic;

import com.example.demo.models.Vacante;
import com.example.demo.persistence.VacanteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VacanteBusinessLogic {

    @Autowired
    private VacanteRepository repository;

    public String guardarVacante(Vacante vacante) {
        String validacion = validar(vacante);
        if (validacion != null) return validacion;
        boolean guardado = repository.guardar(vacante);
        return guardado ? "Vacante guardada correctamente" : "Error al guardar la vacante";
    }

    public Vacante consultarPorId(int id) {
        if (id <= 0) return null;
        return repository.consultarPorId(id);
    }

    public List<Vacante> consultarTodas() {
        return repository.consultarTodos();
    }

    public List<Vacante> consultarPorEmpresa(int empresaId) {
        if (empresaId <= 0) return List.of();
        return repository.consultarPorEmpresa(empresaId);
    }

    public List<Vacante> consultarPorUsuario(int usuarioId) {
        if (usuarioId <= 0) return List.of();
        return repository.consultarPorUsuario(usuarioId);
    }

    public String actualizarVacante(Vacante vacante) {
        if (vacante.getId() <= 0) return "ID inválido para actualizar";
        String validacion = validar(vacante);
        if (validacion != null) return validacion;
        boolean actualizado = repository.actualizar(vacante);
        return actualizado ? "Vacante actualizada correctamente" : "Error al actualizar la vacante";
    }

    public String eliminarVacante(int id) {
        if (id <= 0) return "ID inválido para eliminar";
        boolean eliminado = repository.eliminar(id);
        return eliminado ? "Vacante eliminada correctamente" : "Error al eliminar la vacante (no se encontró)";
    }

    private String validar(Vacante vacante) {
        if (vacante.getEmpresaId() <= 0)
            return "Debes seleccionar una empresa válida";
        if (vacante.getTitulo() == null || vacante.getTitulo().trim().isEmpty())
            return "El título de la vacante es obligatorio";
        if (vacante.getDescripcion() == null || vacante.getDescripcion().trim().isEmpty())
            return "La descripción es obligatoria";
        if (vacante.getTipoContrato() == null || vacante.getTipoContrato().trim().isEmpty())
            return "El tipo de contrato es obligatorio";
        return null;
    }
}
