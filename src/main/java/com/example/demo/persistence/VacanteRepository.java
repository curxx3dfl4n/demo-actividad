package com.example.demo.persistence;

import com.example.demo.database.Conexion;
import com.example.demo.models.Vacante;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Repository
public class VacanteRepository {

    public boolean guardar(Vacante vacante) {
        String sql = "INSERT INTO vacantes (empresa_id, titulo, descripcion, ubicacion, salario, tipo_contrato, estado) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = Conexion.conectar();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, vacante.getEmpresaId());
            ps.setString(2, vacante.getTitulo());
            ps.setString(3, vacante.getDescripcion());
            ps.setString(4, vacante.getUbicacion());
            ps.setString(5, vacante.getSalario());
            ps.setString(6, vacante.getTipoContrato());
            ps.setString(7, vacante.getEstado() != null ? vacante.getEstado() : "abierta");

            int affected = ps.executeUpdate();
            if (affected > 0) {
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) {
                        vacante.setId(rs.getInt(1));
                    }
                }
                return true;
            }
            return false;
        } catch (SQLException e) {
            throw new RuntimeException("Error al guardar vacante: " + e.getMessage(), e);
        }
    }

    public Vacante consultarPorId(int id) {
        String sql = "SELECT v.*, e.nombre_empresa FROM vacantes v JOIN empresas e ON v.empresa_id = e.id WHERE v.id = ?";
        try (Connection conn = Conexion.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapearVacante(rs);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al consultar vacante por ID: " + e.getMessage(), e);
        }
        return null;
    }

    public List<Vacante> consultarTodos() {
        List<Vacante> lista = new ArrayList<>();
        String sql = "SELECT v.*, e.nombre_empresa FROM vacantes v JOIN empresas e ON v.empresa_id = e.id ORDER BY v.id DESC";
        try (Connection conn = Conexion.conectar();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(mapearVacante(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al consultar todas las vacantes: " + e.getMessage(), e);
        }
        return lista;
    }

    public List<Vacante> consultarPorEmpresa(int empresaId) {
        List<Vacante> lista = new ArrayList<>();
        String sql = "SELECT v.*, e.nombre_empresa FROM vacantes v JOIN empresas e ON v.empresa_id = e.id WHERE v.empresa_id = ? ORDER BY v.id DESC";
        try (Connection conn = Conexion.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, empresaId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapearVacante(rs));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al consultar vacantes por empresa: " + e.getMessage(), e);
        }
        return lista;
    }

    public List<Vacante> consultarPorUsuario(int usuarioId) {
        List<Vacante> lista = new ArrayList<>();
        String sql = "SELECT v.*, e.nombre_empresa " +
                "FROM vacantes v " +
                "JOIN empresas e ON v.empresa_id = e.id " +
                "WHERE e.usuario_id = ? " +
                "ORDER BY v.id DESC";
        try (Connection conn = Conexion.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, usuarioId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapearVacante(rs));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al consultar vacantes por usuario: " + e.getMessage(), e);
        }
        return lista;
    }

    public boolean actualizar(Vacante vacante) {
        String sql = "UPDATE vacantes SET empresa_id=?, titulo=?, descripcion=?, ubicacion=?, salario=?, tipo_contrato=?, estado=? WHERE id=?";
        try (Connection conn = Conexion.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, vacante.getEmpresaId());
            ps.setString(2, vacante.getTitulo());
            ps.setString(3, vacante.getDescripcion());
            ps.setString(4, vacante.getUbicacion());
            ps.setString(5, vacante.getSalario());
            ps.setString(6, vacante.getTipoContrato());
            ps.setString(7, vacante.getEstado());
            ps.setInt(8, vacante.getId());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Error al actualizar vacante: " + e.getMessage(), e);
        }
    }

    public boolean eliminar(int id) {
        String sql = "DELETE FROM vacantes WHERE id = ?";
        try (Connection conn = Conexion.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Error al eliminar vacante: " + e.getMessage(), e);
        }
    }

    private Vacante mapearVacante(ResultSet rs) throws SQLException {
        Vacante v = new Vacante();
        v.setId(rs.getInt("id"));
        v.setEmpresaId(rs.getInt("empresa_id"));
        v.setNombreEmpresa(rs.getString("nombre_empresa"));
        v.setTitulo(rs.getString("titulo"));
        v.setDescripcion(rs.getString("descripcion"));
        v.setUbicacion(rs.getString("ubicacion"));
        v.setSalario(rs.getString("salario"));
        v.setTipoContrato(rs.getString("tipo_contrato"));
        v.setFechaPublicacion(rs.getTimestamp("fecha_publicacion"));
        v.setEstado(rs.getString("estado"));
        return v;
    }
}
