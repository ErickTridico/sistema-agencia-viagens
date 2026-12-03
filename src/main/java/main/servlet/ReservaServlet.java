
package main.servlet;

import java.io.IOException;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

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
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        try {

            String dataTexto = request.getParameter("data");

            if (dataTexto == null || dataTexto.trim().isEmpty()) {
                mostrarResultado(
                    request, response, "erro",
                    "Data inválida",
                    "Informe a data da viagem."
                );
                return;
            }

            LocalDate data = LocalDate.parse(dataTexto);

            if (!data.isAfter(LocalDate.now())) {
                mostrarResultado(
                    request, response, "erro",
                    "Data inválida",
                    "A data da viagem deve ser posterior à data atual."
                );
                return;
            }

            int idCliente = Integer.parseInt(
                request.getParameter("idCliente")
            );

            int idPacote = Integer.parseInt(
                request.getParameter("idPacote")
            );

            int quantidade = Integer.parseInt(
                request.getParameter("quantidade")
            );

            if (idCliente <= 0 || idPacote <= 0) {
                mostrarResultado(
                    request, response, "erro",
                    "Dados inválidos",
                    "Informe IDs de cliente e pacote maiores que zero."
                );
                return;
            }

            if (quantidade <= 0) {
                mostrarResultado(
                    request, response, "erro",
                    "Quantidade inválida",
                    "A quantidade de passageiros deve ser maior que zero."
                );
                return;
            }

            Reserva reserva = new Reserva(
                0, data, null, null,
                "Pendente", null, quantidade
            );

            ReservaDAO dao = new ReservaDAO();

            int codigo = dao.cadastrarReserva(
                reserva, idCliente, idPacote
            );

            mostrarResultado(
                request, response, "sucesso",
                "Reserva cadastrada com sucesso!",
                "A reserva foi registrada com o código: " + codigo
            );

        } catch (NumberFormatException
                | DateTimeParseException e) {

            mostrarResultado(
                request, response, "erro",
                "Dados inválidos",
                "Verifique a data, os IDs e a quantidade de passageiros informados."
            );

        } catch (SQLException e) {

            String mensagem = e.getMessage();

            if ("Não há vagas suficientes para esta reserva."
                    .equals(mensagem)) {

                mostrarResultado(
                    request, response, "erro",
                    "Pacote sem vagas suficientes",
                    "Não há vagas suficientes para realizar esta reserva."
                );

            } else if ("Cliente não encontrado.".equals(mensagem)) {

                mostrarResultado(
                    request, response, "erro",
                    "Cliente não encontrado",
                    "Verifique o ID do cliente informado."
                );

            } else if ("Pacote não encontrado.".equals(mensagem)) {

                mostrarResultado(
                    request, response, "erro",
                    "Pacote não encontrado",
                    "Verifique o ID do pacote informado."
                );

            } else if ("A data da viagem deve ser posterior à data atual."
                    .equals(mensagem)) {

                mostrarResultado(
                    request, response, "erro",
                    "Data inválida",
                    mensagem
                );

            } else if ("Dados inválidos.".equals(mensagem)) {

                mostrarResultado(
                    request, response, "erro",
                    "Dados inválidos",
                    "Informe IDs e quantidade válidos para a reserva."
                );

            } else {
                throw new ServletException(
                    "Erro ao cadastrar reserva.", e
                );
            }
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
            "/admin/resultado-cadastro-reserva.jsp"
        ).forward(request, response);
    }
}
