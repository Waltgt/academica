package com.upana.academica.dao;

import com.upana.academica.config.ConexionBD;
import com.upana.academica.model.Carrera;
import com.upana.academica.model.Estudiante;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CarreraDoaImpl {


    public boolean insertar(Carrera e) throws SQLException {
        String sql = "INSERT INTO carreras "
                + "(nombre_carrera, facultad) "
                + "VALUES (?, ?)";

        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, e.getNombreCarrera());
            ps.setString(2, e.getFacultad());
            return ps.executeUpdate() > 0;
        }
    }
    // ── CONSULTAR POR ID ─────────────────────────────────────────
    public Carrera obtenerPorId(int id) throws SQLException {
        String sql = "SELECT * FROM carreras WHERE id_carrera = ?";
        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapearFila(rs);
            }
        }
        return null;
    }
    // ── LISTAR TODOS ─────────────────────────────────────────────
    public List<Carrera> listarTodos() throws SQLException {
        List<Carrera> lista = new ArrayList<>();
        String sql = "SELECT * FROM carreras ORDER BY facultad";
        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) lista.add(mapearFila(rs));
        }
        return lista;
    }
    // ── ACTUALIZAR ───────────────────────────────────────────────
    public boolean actualizar(Carrera e) throws SQLException {
        String sql = "UPDATE carreras SET "
                + "nombre_carrera=? "
                + "WHERE codigo_carrera=?";
        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, e.getNombreCarrera());
            ps.setString(2, e.getCodigoCarrera());
            return ps.executeUpdate() > 0;
        }
    }
    // ── ELIMINAR ─────────────────────────────────────────────────
    public boolean eliminar(int id) throws SQLException {
        String sql = "DELETE FROM carreras WHERE id_carrera = ?";
        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    // ── MÉTODO PRIVADO: mapear ResultSet → Estudiante ────────────
    private Carrera mapearFila(ResultSet rs) throws SQLException {
        Carrera e = new Carrera();
        e.setIdCarrera(rs.getInt("id_carrera"));
        e.setCodigoCarrera(rs.getString("codigo_carrera"));
        e.setNombreCarrera(rs.getString("nombre_carrera"));
        e.setFacultad(rs.getString("facultad"));
        return e;
    }

}
