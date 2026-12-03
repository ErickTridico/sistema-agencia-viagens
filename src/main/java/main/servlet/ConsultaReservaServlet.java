
package main.servlet;

import java.io.IOException;
import java.sql.SQLException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import main.Reserva;
import main.dao.ReservaDAO;

@WebServlet("/consultar-reserva")
public class ConsultaReservaServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        int codigo;

        try {
            codigo = Integer.parseInt(
                request.getParameter("codigo")
            );

            if (codigo <= 0) {
                throw new NumberFormatException();
            }

        } catch (NumberFormatException e) {
            response.sendRedirect(
                request.getContextPath()
                + "/admin/consultar-reserva.html?erro=codigo-invalido"
            );
            return;
        }

        ReservaDAO dao = new ReservaDAO();

        try {
            Reserva reserva = dao.consultarReserva(codigo);

            if (reserva != null) {

                request.setAttribute("reserva", reserva);

                request.getRequestDispatcher(
                    "/admin/resultado-reserva.jsp"
                ).forward(request, response);

            } else {

                response.sendRedirect(
                    request.getContextPath()
                    + "/admin/consultar-reserva.html?erro=nao-encontrada"
                );
            }

        } catch (SQLException e) {
            throw new ServletException(
                "Erro ao consultar reserva.", e
            );
        }
    }
}
