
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
import jakarta.servlet.http.HttpSession;

import main.Funcionario;
import main.dao.AutenticacaoDAO;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String email = request.getParameter("email");
        String senhaTexto = request.getParameter("senha");

        if (email == null || senhaTexto == null
                || email.trim().isEmpty()
                || senhaTexto.isEmpty()) {

            response.sendRedirect(
                request.getContextPath()
                + "/login.html?erro=dados-invalidos"
            );
            return;
        }

        char[] senha = senhaTexto.toCharArray();

        try {
            AutenticacaoDAO dao = new AutenticacaoDAO();

            Funcionario funcionario = dao.autenticar(
                email.trim(),
                senha
            );

            if (funcionario == null) {
                response.sendRedirect(
                    request.getContextPath()
                    + "/login.html?erro=credenciais"
                );
                return;
            }

            HttpSession sessao = request.getSession(true);

            // Proteção contra Session Fixation.
            request.changeSessionId();

            // Remove qualquer autenticação anterior.
            sessao.removeAttribute("funcionarioLogado");

            sessao.setAttribute(
                "funcionarioLogado",
                funcionario
            );

            // Sessão expira após 30 minutos de inatividade.
            sessao.setMaxInactiveInterval(30 * 60);

            response.sendRedirect(
                request.getContextPath()
                + "/admin/index.jsp"
            );

        } catch (SQLException | GeneralSecurityException e) {

            getServletContext().log(
                "Erro ao realizar autenticação.",
                e
            );

            throw new ServletException(
                "Erro ao realizar autenticação.", e
            );

        } finally {
            Arrays.fill(senha, '\0');
        }
    }
}
