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

        if (nome == null || nome.isBlank()
                || email == null || email.isBlank()
                || cargo == null || cargo.isBlank()
                || matriculaTexto == null || matriculaTexto.isBlank()
                || senha == null || senha.length() < 8) {

            request.setAttribute("sucesso", false);
            request.setAttribute("mensagem",
                    "Preencha todos os campos corretamente. A senha deve ter pelo menos 8 caracteres.");

            request.getRequestDispatcher(
                    "/admin/resultado-cadastro-funcionario.jsp")
                    .forward(request, response);

            return;
        }

        int matricula;

        try {
            matricula = Integer.parseInt(matriculaTexto);

            if (matricula <= 0) {
                throw new NumberFormatException();
            }

        } catch (NumberFormatException e) {

            request.setAttribute("sucesso", false);
            request.setAttribute("mensagem",
                    "A matrícula informada é inválida.");

            request.getRequestDispatcher(
                    "/admin/resultado-cadastro-funcionario.jsp")
                    .forward(request, response);

            return;
        }

        char[] senhaCaracteres = senha.toCharArray();

        try {
            String senhaHash = SenhaUtil.gerarHash(senhaCaracteres);

            Funcionario funcionario =
                    new Funcionario(nome, email, cargo, matricula);

            UsuarioDAO dao = new UsuarioDAO();
            dao.cadastrarFuncionario(funcionario, senhaHash);

            request.setAttribute("sucesso", true);
            request.setAttribute("mensagem",
                    "O funcionário foi cadastrado com sucesso!");

        } catch (SQLException e) {

            getServletContext().log(
                    "Erro ao cadastrar funcionário.", e);

            request.setAttribute("sucesso", false);
            request.setAttribute("mensagem",
                    "Não foi possível cadastrar o funcionário. Verifique se o e-mail ou a matrícula já estão cadastrados.");

        } catch (GeneralSecurityException e) {

            getServletContext().log(
                    "Erro ao gerar hash da senha.", e);

            request.setAttribute("sucesso", false);
            request.setAttribute("mensagem",
                    "Ocorreu um erro ao proteger a senha. Tente novamente.");

        } finally {
            Arrays.fill(senhaCaracteres, '\0');
        }

        request.getRequestDispatcher(
                "/admin/resultado-cadastro-funcionario.jsp")
                .forward(request, response);
    }
}