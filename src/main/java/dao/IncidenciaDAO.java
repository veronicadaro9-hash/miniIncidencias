package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import modelo.Incidencia;

/** Acceso a la tabla incidencia: aquí está todo el SQL de la aplicación. */
public class IncidenciaDAO {

    /** @return todas las incidencias, por orden de alta */
    public List<Incidencia> listar() throws SQLException {
        List<Incidencia> incidencias = new ArrayList<>();

        String sql = "SELECT id, titulo, aula FROM incidencia ORDER BY id";
        try (Connection con = Conexion.obtener();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Incidencia i = new Incidencia();
                i.setId(rs.getInt("id"));
                i.setTitulo(rs.getString("titulo"));

                i.setAula(rs.getString("aula"));
                incidencias.add(i);
            }
        }
        return incidencias;
    }

    /** Guarda una incidencia nueva. */
    public void insertar(Incidencia i) throws SQLException {

        String sql = "INSERT INTO incidencia (titulo,aula) VALUES (?,?)";
        try (Connection con = Conexion.obtener();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, i.getTitulo());
            ps.setString(2, i.getAula());
            ps.executeUpdate();
        }
    }
}


