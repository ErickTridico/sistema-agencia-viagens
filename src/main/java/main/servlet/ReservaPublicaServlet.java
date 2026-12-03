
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

import main.Cliente;
import main.Reserva;
import main.dao.UsuarioDAO;
import main.dao.ReservaDAO;

@WebServlet("/reserva-publica")
public class ReservaPublicaServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String nome = request.getParameter("nome");
        String email = request.getParameter("email");
        String telefone = request.getParameter("telefone");
        String cpf = request.getParameter("cpf");
        String dataTexto = request.getParameter("data");
        String idPacoteTexto = request.getParameter("idPacote");
        String quantidadeTexto = request.getParameter("quantidade");

        nome = nome == null ? "" : nome.trim();
        email = email == null ? "" : email.trim();
        telefone = telefone == null ? "" : telefone.trim();
        cpf = cpf == null ? "" : cpf.trim();

        String cpfNumeros = cpf.replaceAll("\\D", "");
        String telefoneNumeros = telefone.replaceAll("\\D", "");

        // Validação dos dados pessoais

        if (nome.isBlank() || email.isBlank()
                || telefone.isBlank() || cpf.isBlank()) {

            exibirResultado(request, response, false,
                    "Preencha todos os dados pessoais.");
            return;
        }

        if (nome.length() > 100) {
            exibirResultado(request, response, false,
                    "O nome deve possuir no máximo 100 caracteres.");
            return;
        }

        if (email.length() > 100
                || !email.matches(
                "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {

            exibirResultado(request, response, false,
                    "Informe um endereço de e-mail válido.");
            return;
        }

        if (!cpfNumeros.matches("\\d{11}")) {
            exibirResultado(request, response, false,
                    "O CPF deve conter 11 números.");
            return;
        }

        if (!telefoneNumeros.matches("\\d{10,11}")) {
            exibirResultado(request, response, false,
                    "Informe um telefone com DDD e número válido.");
            return;
        }

        // Validação da data

        LocalDate data;

        try {

            if (dataTexto == null || dataTexto.isBlank()) {
                throw new DateTimeParseException(
                        "Data não informada.", "", 0);
            }

            data = LocalDate.parse(dataTexto);

            if (!data.isAfter(LocalDate.now())) {
                exibirResultado(request, response, false,
                        "A data da viagem deve ser posterior à data atual.");
                return;
            }

        } catch (DateTimeParseException e) {

            exibirResultado(request, response, false,
                    "Informe uma data de viagem válida.");
            return;
        }

        // Validação do pacote e da quantidade

        int idPacote;
        int quantidade;

        try {

            idPacote = Integer.parseInt(idPacoteTexto);
            quantidade = Integer.parseInt(quantidadeTexto);

            if (idPacote <= 0 || quantidade <= 0) {
                throw new NumberFormatException();
            }

        } catch (NumberFormatException | NullPointerException e) {

            exibirResultado(request, response, false,
                    "Pacote ou quantidade de passageiros inválidos.");
            return;
        }

        try {

            UsuarioDAO usuarioDAO = new UsuarioDAO();

            // Procura um cliente já cadastrado pelo CPF

            int idCliente = usuarioDAO.buscarIdClientePorCpf(cpfNumeros);

            if (idCliente == 0) {

                // Cliente ainda não cadastrado: realiza o cadastro

                Cliente cliente = new Cliente(
                        nome,
                        email,
                        telefone,
                        cpfNumeros
                );

                try {

                    idCliente = usuarioDAO.cadastrarCliente(cliente);

                } catch (SQLException e) {

                    // Se o CPF foi cadastrado simultaneamente,
                    // tenta localizar novamente o cliente.

                    if (e.getErrorCode() == 1062) {

                        idCliente = usuarioDAO.buscarIdClientePorCpf(
                                cpfNumeros
                        );

                        if (idCliente == 0) {
                            exibirResultado(request, response, false,
                                    "Este e-mail já está cadastrado. "
                                    + "Verifique os dados informados.");
                            return;
                        }

                    } else {
                        throw e;
                    }
                }
            }

            // Cria a reserva com a quantidade solicitada

            Reserva reserva = new Reserva(
                    0,
                    data,
                    null,
                    null,
                    "Pendente",
                    null,
                    quantidade
            );

            ReservaDAO reservaDAO = new ReservaDAO();

            int codigo = reservaDAO.cadastrarReserva(
                    reserva,
                    idCliente,
                    idPacote
            );

            // Consulta os dados completos da reserva criada

            Reserva reservaCriada = reservaDAO.consultarReserva(codigo);

            request.setAttribute("reserva", reservaCriada);
            request.setAttribute("codigoReserva", codigo);

            exibirResultado(request, response, true,
                    "Sua solicitação de reserva foi realizada com sucesso!");

        } catch (SQLException e) {

            getServletContext().log(
                    "Erro ao processar reserva pública.", e);

            String mensagem = e.getMessage();

            if ("Não há vagas suficientes para esta reserva."
                    .equals(mensagem)) {

                exibirResultado(request, response, false,
                        "Não há vagas suficientes para a quantidade "
                        + "de passageiros solicitada.");

            } else if ("Cliente não encontrado.".equals(mensagem)) {

                exibirResultado(request, response, false,
                        "Não foi possível localizar o cadastro do cliente.");

            } else if ("Pacote não encontrado.".equals(mensagem)) {

                exibirResultado(request, response, false,
                        "O pacote selecionado não foi encontrado.");

            } else if ("A data da viagem deve ser posterior à data atual."
                    .equals(mensagem)) {

                exibirResultado(request, response, false,
                        mensagem);

            } else {

                exibirResultado(request, response, false,
                        "Não foi possível processar sua reserva. "
                        + "Verifique os dados e tente novamente.");
            }
        }
    }

    private void exibirResultado(
            HttpServletRequest request,
            HttpServletResponse response,
            boolean sucesso,
            String mensagem)
            throws ServletException, IOException {

        request.setAttribute("sucesso", sucesso);
        request.setAttribute("mensagem", mensagem);

        request.getRequestDispatcher(
                "/resultado-reserva-publica.jsp"
        ).forward(request, response);
    }
}
