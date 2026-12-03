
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

@WebServlet("/pesquisar-pacotes")
public class PesquisarPacotesServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
                         throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String destino = request.getParameter("destino");

        if (destino == null || destino.trim().isEmpty()) {
            response.sendRedirect(
                    request.getContextPath()
                    + "/consultar-pacotes.html?erro=destino-vazio");
            return;
        }

        destino = destino.trim();

        if (destino.length() > 100) {
            response.sendRedirect(
                    request.getContextPath()
                    + "/consultar-pacotes.html?erro=destino-invalido");
            return;
        }

        try {
            PacoteViagemDAO dao = new PacoteViagemDAO();

            ArrayList<PacoteViagem> pacotes =
                    dao.pesquisarPacotesPorDestino(destino);

            request.setAttribute("pacotes", pacotes);
            request.setAttribute("destinoPesquisado", destino);

            request.getRequestDispatcher(
                    "/resultado-pesquisa-pacotes.jsp")
                    .forward(request, response);

        } catch (SQLException e) {

            getServletContext().log(
                    "Erro ao pesquisar pacotes por destino.", e);

            throw new ServletException(
                    "Erro ao pesquisar pacotes.", e);
        }
    }
}
