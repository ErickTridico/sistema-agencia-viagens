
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
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
                         throws ServletException, IOException {

        String idParametro = request.getParameter("id");

        String caminhoConsulta =
                request.getContextPath() + "/consultar-pacotes.html";

        if (idParametro == null || idParametro.trim().isEmpty()) {
            response.sendRedirect(caminhoConsulta + "?erro=id-invalido");
            return;
        }

        try {
            int id = Integer.parseInt(idParametro.trim());

            if (id <= 0) {
                response.sendRedirect(caminhoConsulta + "?erro=id-invalido");
                return;
            }

            PacoteViagemDAO dao = new PacoteViagemDAO();

            PacoteViagem pacote = dao.buscarPacotePorId(id);

            if (pacote == null) {
                response.sendRedirect(
                        caminhoConsulta + "?erro=nao-encontrado");
                return;
            }

            request.setAttribute("pacote", pacote);

            request.getRequestDispatcher(
                    "/detalhes-pacote.jsp")
                    .forward(request, response);

        } catch (NumberFormatException e) {

            response.sendRedirect(
                    caminhoConsulta + "?erro=id-invalido");

        } catch (SQLException e) {

            getServletContext().log(
                    "Erro ao consultar detalhes do pacote.", e);

            throw new ServletException(
                    "Erro ao consultar detalhes do pacote.", e);
        }
    }
}
