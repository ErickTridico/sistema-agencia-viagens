
package main.servlet;

import java.io.IOException;
import java.sql.SQLException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import main.PacoteViagem;
import main.dao.PacoteViagemDAO;

@WebServlet("/detalhes-pacote")
public class DetalhesPacoteServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String idParametro = request.getParameter("id");

        try {
            int id = Integer.parseInt(idParametro);

            PacoteViagemDAO dao = new PacoteViagemDAO();
            PacoteViagem pacote = dao.buscarPacotePorId(id);

            if (pacote != null) {
                request.setAttribute("pacote", pacote);

                request.getRequestDispatcher("detalhes-pacote.jsp")
                       .forward(request, response);

            } else {
                response.sendRedirect("consultar-pacotes.html?erro=nao-encontrado");
            }

        } catch (NumberFormatException e) {
            response.sendRedirect("consultar-pacotes.html?erro=id-invalido");

        } catch (SQLException e) {
            throw new ServletException("Erro ao consultar detalhes do pacote.", e);
        }
    }
}
