package com.upana.academica.contract;

import com.upana.academica.model.Estudiante;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public interface IEstudianteDao {
    boolean insertar(Estudiante estudiante) throws SQLException;
    Estudiante obtenerPorId(int id) throws SQLException ;
    List<Estudiante> listarTodos() throws SQLException ;
    boolean actualizar(Estudiante estudiante) throws SQLException ;
    boolean eliminar(int id) throws SQLException ;
    Estudiante mapearFila(ResultSet resultSet) throws SQLException ;
}
