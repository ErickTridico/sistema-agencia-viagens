
package main.servlet;

import java.io.IOException;
import java.sql.SQLException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import main.PacoteViagem;
import main.dao.PacoteViagemDAO;

@WebServlet("/pacote")
public class PacoteViagemServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String destino = request.getParameter("destino");
        int duracaoDias = Integer.parseInt(request.getParameter("duracaoDias"));
        double preco = Double.parseDouble(request.getParameter("preco"));
        int idFuncionario = Integer.parseInt(request.getParameter("idFuncionario"));

        String hospedagem = request.getParameter("hospedagem");
        String vooIda = request.getParameter("vooIda");
        String vooVolta = request.getParameter("vooVolta");

        int vagasTotais = Integer.parseInt(request.getParameter("vagasTotais"));

        if (vagasTotais <= 0) {
            response.sendRedirect("cadastro-pacote.html?erro=vagas-invalidas");
            return;
        }

        PacoteViagem pacote = new PacoteViagem(
            destino,
            duracaoDias,
            preco,
            null,
            hospedagem,
            vooIda,
            vooVolta,
            vagasTotais
        );

        PacoteViagemDAO dao = new PacoteViagemDAO();

        try {
            dao.cadastrarPacote(pacote, idFuncionario);
            response.sendRedirect("index.html?cadastro=sucesso");

        } catch (SQLException e) {
            throw new ServletException("Erro ao cadastrar pacote de viagem.", e);
        }
    }
}
