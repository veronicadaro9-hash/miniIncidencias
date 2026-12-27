package web;

import dao.IncidenciaDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;
import modelo.Incidencia;

/**
 * Controlador de la única página: GET enseña la lista (incidencias.jsp)
 * y POST guarda una incidencia nueva y redirige (patrón PRG).
 */
@WebServlet("/incidencias")
public class IncidenciasServlet extends HttpServlet {

    private final IncidenciaDAO dao = new IncidenciaDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            request.setAttribute("incidencias", dao.listar());
            request.getRequestDispatcher("/WEB-INF/incidencias.jsp").forward(request, response);
        } catch (SQLException e) {
            throw new ServletException("No se pueden leer las incidencias", e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String titulo = request.getParameter("titulo");
        // La misma comprobación que incidencias.js: aquí no se la puede saltar nadie
        String aula = request.getParameter("aula");
        if (titulo == null || titulo.trim().length() < 3) {
            response.sendRedirect("incidencias?error=titulo");
            return;
        }
        Incidencia i = new Incidencia();
        i.setTitulo(titulo.trim());
        i.setAula(aula);
        
        try {
            dao.insertar(i);
            response.sendRedirect("incidencias");
        } catch (SQLException e) {
            throw new ServletException("No se puede guardar la incidencia", e);
        }
    }
}
