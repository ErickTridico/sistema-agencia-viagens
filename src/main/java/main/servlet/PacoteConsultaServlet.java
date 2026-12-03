
package main.servlet;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import main.PacoteViagem;
import main.dao.PacoteViagemDAO;

@WebServlet("/consultar-pacotes")
public class PacoteConsultaServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
                         throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        try {
            PacoteViagemDAO dao = new PacoteViagemDAO();

            ArrayList<PacoteViagem> pacotes = dao.listarPacotes();

            request.setAttribute("pacotes", pacotes);

            request.getRequestDispatcher(
                    "/resultado-pacotes.jsp")
                    .forward(request, response);

        } catch (SQLException e) {

            getServletContext().log(
                    "Erro ao consultar pacotes de viagem.", e);

            throw new ServletException(
                    "Erro ao consultar pacotes de viagem.", e);
        }
    }
}
