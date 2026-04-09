package com.upana.academica.dao;

import com.upana.academica.config.ConexionBD;
import com.upana.academica.contract.IEstudianteDao;
import com.upana.academica.model.Estudiante;
import com.upana.academica.model.EstudianteCarrera;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EstudianteDaoImpl implements IEstudianteDao {

    @Override
    public boolean insertar(Estudiante e) throws SQLException {
        String sql = "INSERT INTO estudiantes "
                + "(carne, primer_nombre, apellido, email, telefono, "
                + " fecha_inscripcion, id_carrera) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";
// try-with-resources: cierra Statement automáticamente
        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, e.getCarne());
            ps.setString(2, e.getPrimerNombre());
            ps.setString(3, e.getApellido());
            ps.setString(4, e.getEmail());
// telefono puede ser nulo
            if (e.getTelefono() != null)
                ps.setString(5, e.getTelefono());
            else
                ps.setNull(5, Types.VARCHAR);
            ps.setDate(6, Date.valueOf(e.getFechaInscripcion()));
            ps.setInt(7, e.getIdCarrera());
            return ps.executeUpdate() > 0;
        }
    }

    @Override
    // ── CONSULTAR POR ID ─────────────────────────────────────────
    public Estudiante obtenerPorId(int id) throws SQLException {
        String sql = "SELECT * FROM estudiantes WHERE id_estudiante = ?";
        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapearFila(rs);
            }
        }
        return null;
    }

    @Override
    // ── LISTAR TODOS ─────────────────────────────────────────────
    public List<Estudiante> listarTodos() throws SQLException {
        List<Estudiante> lista = new ArrayList<>();
        String sql = "SELECT * FROM estudiantes ORDER BY apellido";
        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) lista.add(mapearFila(rs));
        }
        return lista;
    }

    @Override
    // ── ACTUALIZAR ───────────────────────────────────────────────
    public boolean actualizar(Estudiante e) throws SQLException {
        String sql = "UPDATE estudiantes SET "
                + "primer_nombre=?, apellido=?, email=?, telefono=? "
                + "WHERE id_estudiante=?";
        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, e.getPrimerNombre());
            ps.setString(2, e.getApellido());
            ps.setString(3, e.getEmail());
            if (e.getTelefono() != null) ps.setString(4, e.getTelefono());
            else ps.setNull(4, Types.VARCHAR);
            ps.setInt(5, e.getIdEstudiante());
            return ps.executeUpdate() > 0;
        }
    }

    @Override
    // ── ELIMINAR ─────────────────────────────────────────────────
    public boolean eliminar(int id) throws SQLException {
        String sql = "DELETE FROM estudiantes WHERE id_estudiante = ?";
        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    @Override
    // ── MÉTODO PRIVADO: mapear ResultSet → Estudiante ────────────
    public Estudiante mapearFila(ResultSet rs) throws SQLException {
        Estudiante e = new Estudiante();
        e.setIdEstudiante(rs.getInt("id_estudiante"));
        e.setCarne(rs.getString("carne"));
        e.setPrimerNombre(rs.getString("primer_nombre"));
        e.setApellido(rs.getString("apellido"));
        e.setEmail(rs.getString("email"));
        e.setTelefono(rs.getString("telefono")); // puede ser null
        Date d = rs.getDate("fecha_inscripcion");
        if (d != null) e.setFechaInscripcion(d.toLocalDate());
        e.setIdCarrera(rs.getInt("id_carrera"));
        return e;
    }

    public List<Estudiante> buscarPorApellido(String apellido) throws SQLException {
        List<Estudiante> lista = new ArrayList<>();
        String sql = "SELECT * FROM estudiantes WHERE apellido LIKE ?";

        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, "%" + apellido + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) lista.add(mapearFila(rs));
            }

        }
        return lista;
    }

    public int contarEstudiantesPorCarrera(int idCarrera) throws SQLException {
        String sql = "SELECT COUNT(*) FROM estudiantes WHERE id_carrera = ?";
        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idCarrera);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next())
                    return rs.getInt(1);
            }
        }
        return 0;
    }

    public List<EstudianteCarrera> listarEstudiantesConCarrera() throws SQLException {
        List<EstudianteCarrera> lista = new ArrayList<>();
        String sql = "SELECT CONCAT(e.primer_nombre,' ',e.apellido) as nombre_estudiante, c.nombre_carrera " +
                "FROM estudiantes e " +
                "JOIN carreras c ON c.id_carrera = e.id_carrera";
        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next())
                lista.add(mapearEstudianteCarrera(rs));
        }
        return lista;
    }

    private EstudianteCarrera mapearEstudianteCarrera(ResultSet rs) throws SQLException {
        return new EstudianteCarrera(rs.getString("nombre_estudiante"), rs.getString("nombre_carrera"));
    }
}
