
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

        int codigo;

        try {
            codigo = Integer.parseInt(request.getParameter("codigo"));
        } catch (NumberFormatException e) {
            response.sendRedirect("index.html?reserva=codigo-invalido");
            return;
        }

        String acao = request.getParameter("acao");
        ReservaDAO dao = new ReservaDAO();

        try {
            boolean sucesso;

            if ("confirmar".equals(acao)) {

                sucesso = dao.confirmarReserva(codigo);

                if (sucesso) {
                    response.sendRedirect("index.html?reserva=confirmada");
                } else {
                    response.sendRedirect("index.html?reserva=nao-confirmada");
                }

            } else if ("cancelar".equals(acao)) {

                sucesso = dao.cancelarReserva(codigo);

                if (sucesso) {
                    response.sendRedirect("index.html?reserva=cancelada");
                } else {
                    response.sendRedirect("index.html?reserva=nao-cancelada");
                }

            } else {
                response.sendRedirect("index.html?reserva=acao-invalida");
            }

        } catch (SQLException e) {
            throw new ServletException("Erro ao atualizar reserva.", e);
        }
    }
}
