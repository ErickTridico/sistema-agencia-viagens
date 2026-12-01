
package main.servlet;

import java.io.IOException;
import java.sql.SQLException;
import java.time.LocalDate;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import main.Reserva;
import main.dao.ReservaDAO;

@WebServlet("/reserva")
public class ReservaServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        LocalDate data = LocalDate.parse(request.getParameter("data"));
        int idCliente = Integer.parseInt(request.getParameter("idCliente"));
        int idPacote = Integer.parseInt(request.getParameter("idPacote"));

        Reserva reserva = new Reserva(0, data, null, null);
        ReservaDAO dao = new ReservaDAO();

        try {
            dao.cadastrarReserva(reserva, idCliente, idPacote);
            response.sendRedirect("index.html?reserva=sucesso");

        } catch (SQLException e) {
            throw new ServletException("Erro ao cadastrar reserva.", e);
        }
    }
}
