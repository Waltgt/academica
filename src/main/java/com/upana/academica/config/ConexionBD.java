package com.upana.academica.config;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;


public class ConexionBD {

    // NOTA: En producción, leer estas credenciales desde variables
    // de entorno o un archivo .properties cifrado, NUNCA hardcode.
    private static Connection conexion = null;
    // Constructor privado: impide instanciación directa
    private ConexionBD() {}

    public static DatabaseProperties loadDatabaseConfig() {
        Properties props = new Properties();
        DatabaseProperties config = new DatabaseProperties();

        try (InputStream input = ConexionBD.class
                .getClassLoader()
                .getResourceAsStream("config-dev.properties")) {
            props.load(input);

            config.setUrl(props.getProperty("db.url"));
            config.setUser(props.getProperty("db.user"));
            config.setPassword(props.getProperty("db.password"));

        } catch (IOException e) {
            e.printStackTrace();
        }

        return config;
    }

    /**
     * Devuelve la conexión activa. Si está cerrada/nula, la crea.
     */
    public static Connection obtenerConexion() throws SQLException {
        DatabaseProperties properties = loadDatabaseConfig();
        if (conexion == null || conexion.isClosed()) {
            conexion = DriverManager.getConnection(properties.getUrl(), properties.getUser(), properties.getPassword());
        }
        return conexion;
    }

    /** Cierra la conexión de forma segura. */
    public static void cerrarConexion() {
        if (conexion != null) {
            try {
                conexion.close();
            } catch (SQLException e) {
                System.err.println("Error al cerrar conexion: " + e.getMessage());
            }
        }
    }
}
