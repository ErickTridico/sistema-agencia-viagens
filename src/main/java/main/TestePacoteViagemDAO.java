
package main;

import main.dao.PacoteViagemDAO;
import java.sql.SQLException;

public class TestePacoteViagemDAO {

    public static void main(String[] args) {

        Funcionario funcionario = new Funcionario(
            "Funcionario Teste",
            "funcionario.teste@email.com",
            "Atendente",
            123
        );

        PacoteViagem pacote = new PacoteViagem(
            "Florianopolis",
            7,
            2500.00,
            funcionario
        );

        PacoteViagemDAO pacoteDAO = new PacoteViagemDAO();

        try {
            int id = pacoteDAO.cadastrarPacote(pacote, 5);

            System.out.println("Pacote cadastrado com sucesso!");
            System.out.println("ID gerado pelo MySQL: " + id);

        } catch (SQLException e) {
            System.out.println("Erro ao cadastrar pacote:");
            e.printStackTrace();
        }
    }
}
