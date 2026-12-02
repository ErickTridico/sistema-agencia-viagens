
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

        } else if (!cpfValido(cpfNumeros)) {

            erro = "O CPF informado é inválido.";

        } else if (!telefoneNumeros.matches("\\d{10,11}")) {

            erro = "Informe um telefone com DDD e número válido.";

        }

        if (erro != null) {
            exibirResultado(request, response, false, erro);
            return;
        }

        Cliente cliente = new Cliente(
                nome, email, telefone, cpf);

        try {
            UsuarioDAO dao = new UsuarioDAO();
            dao.cadastrarCliente(cliente);

            exibirResultado(request, response, true,
                    "O cliente foi cadastrado com sucesso!");

        } catch (SQLException e) {

            getServletContext().log(
                    "Erro ao cadastrar cliente.", e);

            exibirResultado(request, response, false,
                    "Não foi possível cadastrar o cliente. Verifique se o e-mail ou CPF já estão cadastrados.");
        }
    }

    private boolean cpfValido(String cpf) {

        if (cpf == null || !cpf.matches("\\d{11}")) {
            return false;
        }

        if (cpf.matches("(\\d)\\1{10}")) {
            return false;
        }

        int soma = 0;

        for (int i = 0; i < 9; i++) {
            soma += (cpf.charAt(i) - '0') * (10 - i);
        }

        int primeiroDigito = 11 - (soma % 11);

        if (primeiroDigito >= 10) {
            primeiroDigito = 0;
        }

        if (primeiroDigito != cpf.charAt(9) - '0') {
            return false;
        }

        soma = 0;

        for (int i = 0; i < 10; i++) {
            soma += (cpf.charAt(i) - '0') * (11 - i);
        }

        int segundoDigito = 11 - (soma % 11);

        if (segundoDigito >= 10) {
            segundoDigito = 0;
        }

        return segundoDigito == cpf.charAt(10) - '0';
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
