
package main.servlet;

import java.io.IOException;
import java.security.GeneralSecurityException;
import java.sql.SQLException;
import java.util.Arrays;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import main.Funcionario;
import main.dao.UsuarioDAO;
import main.util.SenhaUtil;

@WebServlet("/funcionario")
public class FuncionarioServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String nome = request.getParameter("nome");
        String email = request.getParameter("email");
        String cargo = request.getParameter("cargo");
        String matriculaTexto = request.getParameter("matricula");
        String senha = request.getParameter("senha");

        nome = nome == null ? "" : nome.trim();
        email = email == null ? "" : email.trim();
        cargo = cargo == null ? "" : cargo.trim();
        matriculaTexto = matriculaTexto == null
                ? "" : matriculaTexto.trim();

        if (nome.isBlank() || email.isBlank()
                || cargo.isBlank() || matriculaTexto.isBlank()
                || senha == null || senha.length() < 8) {

            exibirResultado(request, response, false,
                    "Preencha todos os campos corretamente. "
                    + "A senha deve ter pelo menos 8 caracteres.");
            return;
        }

        if (nome.length() > 100 || email.length() > 100) {

            exibirResultado(request, response, false,
                    "Nome e e-mail devem possuir no máximo 100 caracteres.");
            return;
        }

        if (!email.matches(
                "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {

            exibirResultado(request, response, false,
                    "Informe um endereço de e-mail válido.");
            return;
        }

        if (!cargo.equals("Gerente")
                && !cargo.equals("Analista")
                && !cargo.equals("Atendente")) {

            exibirResultado(request, response, false,
                    "Selecione um cargo válido.");
            return;
        }

        int matricula;

        try {
            matricula = Integer.parseInt(matriculaTexto);

            if (matricula <= 0) {
                throw new NumberFormatException();
            }

        } catch (NumberFormatException e) {

            exibirResultado(request, response, false,
                    "A matrícula informada é inválida.");
            return;
        }

        char[] senhaCaracteres = senha.toCharArray();

        try {
            String senhaHash = SenhaUtil.gerarHash(senhaCaracteres);

            Funcionario funcionario =
                    new Funcionario(nome, email, cargo, matricula);

            UsuarioDAO dao = new UsuarioDAO();
            dao.cadastrarFuncionario(funcionario, senhaHash);

            exibirResultado(request, response, true,
                    "O funcionário foi cadastrado com sucesso!");

        } catch (SQLException e) {

            getServletContext().log(
                    "Erro ao cadastrar funcionário.", e);

            if (e.getErrorCode() == 1062) {
                exibirResultado(request, response, false,
                        "Já existe um funcionário cadastrado com esse e-mail ou matrícula.");
            } else {
                exibirResultado(request, response, false,
                        "Não foi possível cadastrar o funcionário. "
                        + "Verifique os dados informados.");
            }

        } catch (GeneralSecurityException e) {

            getServletContext().log(
                    "Erro ao gerar hash da senha.", e);

            exibirResultado(request, response, false,
                    "Ocorreu um erro ao proteger a senha. Tente novamente.");

        } finally {
            Arrays.fill(senhaCaracteres, '\0');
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
                "/admin/resultado-cadastro-funcionario.jsp")
                .forward(request, response);
    }
}
