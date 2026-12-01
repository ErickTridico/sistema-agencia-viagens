
package main.servlet;

import java.io.IOException;
import java.sql.SQLException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import main.Funcionario;
import main.dao.UsuarioDAO;

@WebServlet("/funcionario")
public class FuncionarioServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String nome = request.getParameter("nome");
        String email = request.getParameter("email");
        String cargo = request.getParameter("cargo");
        int matricula = Integer.parseInt(request.getParameter("matricula"));

        Funcionario funcionario = new Funcionario(nome, email, cargo, matricula);
        UsuarioDAO dao = new UsuarioDAO();

        try {
            dao.cadastrarFuncionario(funcionario);
            response.sendRedirect("index.html?cadastro=sucesso");

        } catch (SQLException e) {
            throw new ServletException("Erro ao cadastrar funcionário.", e);
        }
    }
}
