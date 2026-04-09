package com.upana.academica;

import com.upana.academica.config.ConexionBD;
import com.upana.academica.dao.EstudianteDaoImpl;
import com.upana.academica.model.Estudiante;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        EstudianteDaoImpl dao = new EstudianteDaoImpl();
        try {
            // 1. Insertar
            /*Estudiante nuevo = new Estudiante(
                    "2024-0099", "Carlos", "López",
                    "carlos.lopez@upana.edu.gt", "55559999",
                    LocalDate.now(), 1);
            boolean ok = dao.insertar(nuevo);
            System.out.println("Insertado: " + ok);*/
            // 2. Listar
            List<Estudiante> lista = dao.listarTodos();
            lista.forEach(System.out::println);
            // 3. Actualizar
            /*Estudiante mod = dao.obtenerPorId(1);
            if (mod != null) {
                mod.setTelefono("55500001");
                System.out.println("Actualizado: " + dao.actualizar(mod));
            }*/

            System.out.println("Estudiantes con apellido lópez: "+dao.buscarPorApellido("López"));
            System.out.println("Total de estudiantes por carrera id: 1 :"+dao.contarEstudiantesPorCarrera(1));
            System.out.println("Estudiantes con carrera");
            dao.listarEstudiantesConCarrera().forEach(System.out::println);
        } catch (SQLException ex) {
            System.err.println("Error BD: " + ex.getMessage());
        } finally {
            ConexionBD.cerrarConexion();
        }
    }


}