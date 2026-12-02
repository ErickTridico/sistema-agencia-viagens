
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
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String parametroCodigo = request.getParameter("codigo");
        String acao = request.getParameter("acao");

        int codigo;

        try {
            codigo = Integer.parseInt(parametroCodigo);

            if (codigo <= 0) {
                mostrarResultado(
                    request, response,
                    "erro",
                    "Código inválido",
                    "Informe um código de reserva válido."
                );
                return;
            }

        } catch (NumberFormatException e) {
            mostrarResultado(
                request, response,
                "erro",
                "Código inválido",
                "O código informado não é válido."
            );
            return;
        }

        ReservaDAO dao = new ReservaDAO();

        try {
            boolean sucesso;

            if ("confirmar".equals(acao)) {

                sucesso = dao.confirmarReserva(codigo);

                if (sucesso) {
                    mostrarResultado(
                        request, response,
                        "sucesso",
                        "Reserva confirmada!",
                        "A reserva " + codigo
                        + " foi confirmada com sucesso."
                    );
                } else {
                    mostrarResultado(
                        request, response,
                        "erro",
                        "Não foi possível confirmar",
                        "Verifique se a reserva existe e se ainda está pendente."
                    );
                }

            } else if ("cancelar".equals(acao)) {

                sucesso = dao.cancelarReserva(codigo);

                if (sucesso) {
                    mostrarResultado(
                        request, response,
                        "sucesso",
                        "Reserva cancelada!",
                        "A reserva " + codigo
                        + " foi cancelada com sucesso."
                    );
                } else {
                    mostrarResultado(
                        request, response,
                        "erro",
                        "Não foi possível cancelar",
                        "Verifique se a reserva existe e se pode ser cancelada."
                    );
                }

            } else {
                mostrarResultado(
                    request, response,
                    "erro",
                    "Ação inválida",
                    "A operação solicitada não é reconhecida."
                );
            }

        } catch (SQLException e) {
            getServletContext().log(
                "Erro ao gerenciar a reserva " + codigo, e
            );

            mostrarResultado(
                request, response,
                "erro",
                "Erro ao atualizar reserva",
                "Não foi possível concluir a operação. Tente novamente."
            );
        }
    }

    private void mostrarResultado(
            HttpServletRequest request,
            HttpServletResponse response,
            String tipo,
            String titulo,
            String mensagem)
            throws ServletException, IOException {

        request.setAttribute("tipo", tipo);
        request.setAttribute("titulo", titulo);
        request.setAttribute("mensagem", mensagem);

        request.getRequestDispatcher(
            "/admin/resultado-gerenciamento-reserva.jsp"
        ).forward(request, response);
    }
}
