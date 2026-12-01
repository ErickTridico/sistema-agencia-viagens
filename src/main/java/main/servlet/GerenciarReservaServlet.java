
package main.servlet;

import java.io.IOException;
import java.sql.SQLException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import main.dao.ReservaDAO;

@WebServlet("/gerenciar-reserva")
public class GerenciarReservaServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        int codigo = Integer.parseInt(request.getParameter("codigo"));
        String acao = request.getParameter("acao");

        ReservaDAO dao = new ReservaDAO();

        try {
            if ("confirmar".equals(acao)) {
                dao.confirmarReserva(codigo);

            } else if ("cancelar".equals(acao)) {
                dao.cancelarReserva(codigo);

            } else {
                throw new ServletException("Ação inválida.");
            }

            response.sendRedirect("index.html?reserva=atualizada");

        } catch (SQLException e) {
            throw new ServletException("Erro ao atualizar reserva.", e);
        }
    }
}
