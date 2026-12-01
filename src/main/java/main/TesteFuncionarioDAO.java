
package main;

import main.dao.UsuarioDAO;
import java.sql.SQLException;

public class TesteFuncionarioDAO {

    public static void main(String[] args) {

        Funcionario funcionario = new Funcionario(
            "Funcionario Teste",
            "funcionario.teste." + System.currentTimeMillis() + "@email.com",
            "Atendente",
            (int) (System.currentTimeMillis() % 1000000)
        );

        UsuarioDAO usuarioDAO = new UsuarioDAO();

        try {
            int id = usuarioDAO.cadastrarFuncionario(funcionario);

            System.out.println("Funcionario cadastrado com sucesso!");
            System.out.println("ID gerado pelo MySQL: " + id);

        } catch (SQLException e) {
            System.out.println("Erro ao cadastrar funcionario:");
            e.printStackTrace();
        }
    }
}
