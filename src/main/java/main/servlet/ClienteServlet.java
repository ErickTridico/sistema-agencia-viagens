
package main.servlet;

import java.io.IOException;
import java.sql.SQLException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import main.Cliente;
import main.dao.UsuarioDAO;

@WebServlet("/cliente")
public class ClienteServlet extends HttpServlet {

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

        nome = nome == null ? "" : nome.trim();
        email = email == null ? "" : email.trim();
        telefone = telefone == null ? "" : telefone.trim();
        cpf = cpf == null ? "" : cpf.trim();

        String telefoneNumeros = telefone.replaceAll("\\D", "");
        String cpfNumeros = cpf.replaceAll("\\D", "");

        String erro = null;

        if (nome.isBlank() || email.isBlank()
                || telefone.isBlank() || cpf.isBlank()) {

            erro = "Preencha todos os campos.";

        } else if (nome.length() > 150) {

            erro = "O nome informado é muito longo.";

        } else if (!email.matches(
                "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")
                || email.length() > 150) {

            erro = "Informe um endereço de e-mail válido.";

        } else if (!cpfNumeros.matches("\\d{11}")) {

            // Projeto acadêmico: aceita qualquer CPF com 11 números,
            // sem conferir os dígitos verificadores.
            erro = "O CPF deve conter 11 números.";

        } else if (!telefoneNumeros.matches("\\d{10,11}")) {

            erro = "Informe um telefone com DDD e número válido.";

        }

        if (erro != null) {
            exibirResultado(request, response, false, erro);
            return;
        }

        // Salva só os números do CPF (cabe em CHAR(11) no banco)
        Cliente cliente = new Cliente(
                nome, email, telefone, cpfNumeros);

        try {
            UsuarioDAO dao = new UsuarioDAO();
            int idCliente = dao.cadastrarCliente(cliente);

            // Usado na tela de resultado e ao cadastrar reservas
            request.setAttribute("idCliente", idCliente);

            exibirResultado(request, response, true,
                    "O cliente foi cadastrado com sucesso!");

        } catch (SQLException e) {

            getServletContext().log(
                    "Erro ao cadastrar cliente.", e);

            // 1062 = valor duplicado em coluna UNIQUE (e-mail ou CPF)
            if (e.getErrorCode() == 1062) {
                exibirResultado(request, response, false,
                        "Já existe um cliente cadastrado com esse e-mail ou CPF.");
            } else {
                exibirResultado(request, response, false,
                        "Não foi possível cadastrar o cliente. Erro do banco: "
                        + e.getMessage());
            }
        }
    }

    private void exibirResultado(HttpServletRequest request,
                                 HttpServletResponse response,
                                 boolean sucesso,
                                 String mensagem)
                                 throws ServletException, IOException {

        request.setAttribute("sucesso", sucesso);
        request.setAttribute("mensagem", mensagem);

        request.getRequestDispatcher(
                "/admin/resultado-cadastro-cliente.jsp")
                .forward(request, response);
    }
}
