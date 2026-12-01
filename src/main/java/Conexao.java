package main;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {

    private static final String URL =
            "jdbc:mysql://localhost:3306/agencia_viagens";

    private static final String USUARIO = "root";
    private static final String SENHA = "projeto123";

    public static Connection conectar() {
        try {
            Connection conexao = DriverManager.getConnection(URL, USUARIO, SENHA);
            System.out.println("Conexao com o MySQL realizada com sucesso!");
            return conexao;

        } catch (SQLException e) {
            System.out.println("Erro ao conectar ao MySQL:");
            e.printStackTrace();
            return null;
        }
    }
}