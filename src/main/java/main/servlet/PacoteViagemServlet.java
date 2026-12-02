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
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String destino = request.getParameter("destino");
        String duracaoTexto = request.getParameter("duracaoDias");
        String precoTexto = request.getParameter("preco");
        String funcionarioTexto = request.getParameter("idFuncionario");
        String hospedagem = request.getParameter("hospedagem");
        String vooIda = request.getParameter("vooIda");
        String vooVolta = request.getParameter("vooVolta");
        String vagasTexto = request.getParameter("vagasTotais");

        if (destino == null || destino.isBlank()
                || duracaoTexto == null || duracaoTexto.isBlank()
                || precoTexto == null || precoTexto.isBlank()
                || funcionarioTexto == null || funcionarioTexto.isBlank()
                || hospedagem == null || hospedagem.isBlank()
                || vooIda == null || vooIda.isBlank()
                || vooVolta == null || vooVolta.isBlank()
                || vagasTexto == null || vagasTexto.isBlank()) {

            exibirResultado(request, response, false,
                    "Preencha todos os campos antes de cadastrar.");
            return;
        }

        try {
            int duracaoDias = Integer.parseInt(duracaoTexto);
            double preco = Double.parseDouble(precoTexto);
            int idFuncionario = Integer.parseInt(funcionarioTexto);
            int vagasTotais = Integer.parseInt(vagasTexto);

            if (duracaoDias <= 0 || !Double.isFinite(preco)
                    || preco <= 0 || idFuncionario <= 0
                    || vagasTotais <= 0) {

                exibirResultado(request, response, false,
                        "Informe valores válidos para duração, preço, funcionário e quantidade de vagas.");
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
            int idPacote = dao.cadastrarPacote(pacote, idFuncionario);

            request.setAttribute("idPacote", idPacote);

            exibirResultado(request, response, true,
                    "O pacote de viagem foi cadastrado com sucesso!");

        } catch (NumberFormatException e) {

            exibirResultado(request, response, false,
                    "Um ou mais campos numéricos possuem valores inválidos.");

        } catch (SQLException e) {

            getServletContext().log(
                    "Erro ao cadastrar pacote de viagem.", e);

            exibirResultado(request, response, false,
                    "Não foi possível cadastrar o pacote. Verifique os dados e o funcionário responsável.");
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
                "/admin/resultado-cadastro-pacote.jsp")
                .forward(request, response);
    }
}