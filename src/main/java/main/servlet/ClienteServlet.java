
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
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String nome = request.getParameter("nome");
        String email = request.getParameter("email");
        String telefone = request.getParameter("telefone");
        String cpf = request.getParameter("cpf");

        Cliente cliente = new Cliente(nome, email, telefone, cpf);
        UsuarioDAO dao = new UsuarioDAO();

        try {
            dao.cadastrarCliente(cliente);
            response.sendRedirect("index.html?cadastro=sucesso");

        } catch (SQLException e) {
            throw new ServletException("Erro ao cadastrar cliente.", e);
        }
    }
}
