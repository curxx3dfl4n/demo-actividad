package com.example.demo.persistence;

import com.example.demo.database.Conexion;
import com.example.demo.models.Empresa;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Repository
public class EmpresaRepository {

    /**
     * Guarda una nueva empresa en la base de datos.
     * Retorna true si se insertó correctamente.
     */
    public boolean guardarEmpresa(Empresa empresa) {
        String sql = "INSERT INTO empresas (usuario_id, nombre_empresa, descripcion, industria, " +
                "sitio_web, telefono_contacto, direccion, rango_empleados, " +
                "clasificacion_empresa, tipo_entidad, acepta_terminos) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = Conexion.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, empresa.getUsuarioId());
            ps.setString(2, empresa.getNombreEmpresa());
            ps.setString(3, empresa.getDescripcion());
            ps.setString(4, empresa.getIndustria());
            ps.setString(5, empresa.getSitioWeb());
            ps.setString(6, empresa.getTelefonoContacto());
            ps.setString(7, empresa.getDireccion());
            ps.setString(8, empresa.getRangoEmpleados());
            ps.setString(9, empresa.getClasificacionEmpresa());
            ps.setString(10, empresa.getTipoEntidad());
            ps.setBoolean(11, empresa.isAceptaTerminos());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Error al guardar empresa: " + e.getMessage(), e);
        }
    }

    /**
     * Busca una empresa por su ID.
     * Retorna el objeto Empresa o null si no existe.
     */
    public Empresa consultarPorId(int id) {
        String sql = "SELECT * FROM empresas WHERE id = ?";
        try (Connection conn = Conexion.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapearEmpresa(rs);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al consultar empresa por ID: " + e.getMessage(), e);
        }
        return null;
    }

    /**
     * Lista todas las empresas registradas en la base de datos.
     */
    public List<Empresa> consultarTodos() {
        List<Empresa> lista = new ArrayList<>();
        String sql = "SELECT * FROM empresas ORDER BY id DESC";
        try (Connection conn = Conexion.conectar();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(mapearEmpresa(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al consultar todas las empresas: " + e.getMessage(), e);
        }
        return lista;
    }

    /**
     * Lista todas las empresas de un usuario específico (por su ID).
     * Útil para el panel de control.
     */
    public List<Empresa> consultarPorUsuario(int usuarioId) {
        List<Empresa> lista = new ArrayList<>();
        String sql = "SELECT * FROM empresas WHERE usuario_id = ? ORDER BY id DESC";
        try (Connection conn = Conexion.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, usuarioId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapearEmpresa(rs));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al consultar empresas por usuario", e);
        }
        return lista;
    }

    /**
     * Actualiza los datos de una empresa existente.
     * Retorna true si se actualizó correctamente.
     */
    public boolean actualizarEmpresa(Empresa empresa) {
        String sql = "UPDATE empresas SET nombre_empresa=?, descripcion=?, industria=?, " +
                "sitio_web=?, telefono_contacto=?, direccion=?, rango_empleados=?, " +
                "clasificacion_empresa=?, tipo_entidad=?, acepta_terminos=? " +
                "WHERE id=?";

        try (Connection conn = Conexion.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, empresa.getNombreEmpresa());
            ps.setString(2, empresa.getDescripcion());
            ps.setString(3, empresa.getIndustria());
            ps.setString(4, empresa.getSitioWeb());
            ps.setString(5, empresa.getTelefonoContacto());
            ps.setString(6, empresa.getDireccion());
            ps.setString(7, empresa.getRangoEmpleados());
            ps.setString(8, empresa.getClasificacionEmpresa());
            ps.setString(9, empresa.getTipoEntidad());
            ps.setBoolean(10, empresa.isAceptaTerminos());
            ps.setInt(11, empresa.getId());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Error al actualizar empresa: " + e.getMessage(), e);
        }
    }

    /**
     * Elimina una empresa por su ID.
     * Retorna true si se eliminó correctamente.
     */
    public boolean eliminarEmpresa(int id) {
        String sql = "DELETE FROM empresas WHERE id = ?";
        try (Connection conn = Conexion.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Error al eliminar empresa: " + e.getMessage(), e);
        }
    }

    /**
     * Mapea un ResultSet a un objeto Empresa.
     * Es privado porque solo se usa internamente.
     */
    private Empresa mapearEmpresa(ResultSet rs) throws SQLException {
        Empresa e = new Empresa();
        e.setId(rs.getInt("id"));
        e.setUsuarioId(rs.getInt("usuario_id"));
        e.setNombreEmpresa(rs.getString("nombre_empresa"));
        e.setDescripcion(rs.getString("descripcion"));
        e.setIndustria(rs.getString("industria"));
        e.setSitioWeb(rs.getString("sitio_web"));
        e.setTelefonoContacto(rs.getString("telefono_contacto"));
        e.setDireccion(rs.getString("direccion"));
        e.setRangoEmpleados(rs.getString("rango_empleados"));
        e.setClasificacionEmpresa(rs.getString("clasificacion_empresa"));
        e.setTipoEntidad(rs.getString("tipo_entidad"));
        e.setAceptaTerminos(rs.getBoolean("acepta_terminos"));
        return e;
    }
}