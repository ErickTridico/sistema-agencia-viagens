
package main;

import main.dao.UsuarioDAO;
import main.util.SenhaUtil;

import java.sql.SQLException;
import java.security.GeneralSecurityException;
import java.util.Arrays;

public class TesteFuncionarioDAO {

    public static void main(String[] args) {

        Funcionario funcionario = new Funcionario(
            "Funcionario Teste",
            "funcionario.teste." + System.currentTimeMillis() + "@email.com",
            "Atendente",
            (int) (System.currentTimeMillis() % 1000000)
        );

        UsuarioDAO usuarioDAO = new UsuarioDAO();

        char[] senha = "Teste@123".toCharArray();

        try {

            String senhaHash = SenhaUtil.gerarHash(senha);

            int id = usuarioDAO.cadastrarFuncionario(
                funcionario,
                senhaHash
            );

            System.out.println("Funcionario cadastrado com sucesso!");
            System.out.println("ID gerado pelo MySQL: " + id);

        } catch (SQLException | GeneralSecurityException e) {

            System.out.println("Erro ao cadastrar funcionario:");
            e.printStackTrace();

        } finally {
            Arrays.fill(senha, '\0');
        }
    }
}
