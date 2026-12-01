package main;

import main.dao.UsuarioDAO;
import java.sql.SQLException;

public class TesteUsuarioDAO {

    public static void main(String[] args) {

        Cliente cliente = new Cliente(
            "Cliente Teste",
            "teste.dao." + System.currentTimeMillis() + "@email.com",
            "11987654321",
            String.format("%011d", System.currentTimeMillis() % 100000000000L)
        );

        UsuarioDAO usuarioDAO = new UsuarioDAO();

        try {
            int id = usuarioDAO.cadastrarCliente(cliente);

            System.out.println("Cliente cadastrado com sucesso!");
            System.out.println("ID gerado pelo MySQL: " + id);

        } catch (SQLException e) {
            System.out.println("Erro ao cadastrar cliente:");
            e.printStackTrace();
        }
    }
}
