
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

@WebServlet("/consultar-minha-reserva")
public class ConsultaReservaPublicaServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String codigoTexto = request.getParameter("codigo");
        String cpf = request.getParameter("cpf");

        int codigo;

        try {
            codigo = Integer.parseInt(codigoTexto);

        } catch (NumberFormatException | NullPointerException e) {
            exibirResultado(
                request,
                response,
                null,
                "Informe um código de reserva válido."
            );
            return;
        }

        if (codigo <= 0) {
            exibirResultado(
                request,
                response,
                null,
                "Informe um código de reserva válido."
            );
            return;
        }

        if (cpf == null || cpf.isBlank()) {
            exibirResultado(
                request,
                response,
                null,
                "Informe o CPF utilizado na reserva."
            );
            return;
        }

        ReservaDAO dao = new ReservaDAO();

        try {
            Reserva reserva =
                dao.consultarReservaPorCodigoECpf(codigo, cpf);

            if (reserva != null) {
                exibirResultado(
                    request,
                    response,
                    reserva,
                    null
                );
            } else {
                exibirResultado(
                    request,
                    response,
                    null,
                    "Não encontramos uma reserva com os dados informados."
                );
            }

        } catch (SQLException e) {
            getServletContext().log(
                "Erro ao consultar reserva pública.",
                e
            );

            throw new ServletException(
                "Erro ao consultar sua reserva.",
                e
            );
        }
    }

    private void exibirResultado(
            HttpServletRequest request,
            HttpServletResponse response,
            Reserva reserva,
            String mensagem)
            throws ServletException, IOException {

        request.setAttribute("reserva", reserva);
        request.setAttribute("mensagem", mensagem);

        request.getRequestDispatcher(
            "/resultado-consulta-publica.jsp"
        ).forward(request, response);
    }
}
