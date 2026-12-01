package main;

import java.sql.Connection;

public class TesteConexao {

    public static void main(String[] args) {

        Connection conexao = Conexao.conectar();

        if (conexao != null) {
            System.out.println("Banco de dados conectado!");

            try {
                conexao.close();
            } catch (Exception e) {
                e.printStackTrace();
            }

        } else {
            System.out.println("Nao foi possivel conectar ao banco.");
        }
    }
}