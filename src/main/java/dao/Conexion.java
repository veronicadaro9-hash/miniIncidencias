package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/** Los datos de conexión de MiniIncidencias, en un solo sitio. */
public class Conexion {

    private static final String URL = "jdbc:mariadb://localhost:3306/miniincidencias";
    private static final String USUARIO = "root";
    private static final String CLAVE = "";

    public static Connection obtener() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, CLAVE);
    }
}
