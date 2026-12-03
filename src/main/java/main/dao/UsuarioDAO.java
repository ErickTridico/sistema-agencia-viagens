
package main.dao;

import main.Cliente;
import main.Funcionario;
import main.Conexao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UsuarioDAO {

    public int cadastrarCliente(Cliente cliente) throws SQLException {

        if (cliente == null) {
            throw new SQLException("Dados do cliente inválidos.");
        }

        String sqlUsuario =
            "INSERT INTO usuario (nome, email) VALUES (?, ?)";

        String sqlCliente =
            "INSERT INTO cliente (id_usuario, telefone, cpf) VALUES (?, ?, ?)";

        try (Connection conexao = Conexao.conectar()) {

            if (conexao == null) {
                throw new SQLException(
                    "Não foi possível conectar ao banco de dados."
                );
            }

            conexao.setAutoCommit(false);

            try {
                int idUsuario;

                try (PreparedStatement stmt = conexao.prepareStatement(
                        sqlUsuario,
                        PreparedStatement.RETURN_GENERATED_KEYS)) {

                    stmt.setString(1, cliente.getNome());
                    stmt.setString(2, cliente.getEmail());

                    stmt.executeUpdate();

                    try (ResultSet resultado = stmt.getGeneratedKeys()) {

                        if (resultado.next()) {
                            idUsuario = resultado.getInt(1);
                        } else {
                            throw new SQLException(
                                "Não foi possível obter o ID do usuário."
                            );
                        }
                    }
                }

                try (PreparedStatement stmt =
                        conexao.prepareStatement(sqlCliente)) {

                    stmt.setInt(1, idUsuario);
                    stmt.setString(2, cliente.getTelefone());
                    stmt.setString(3, cliente.getCpf());

                    stmt.executeUpdate();
                }

                conexao.commit();

                return idUsuario;

            } catch (SQLException | RuntimeException e) {
                conexao.rollback();
                throw e;
            }
        }
    }

    public int cadastrarFuncionario(
            Funcionario funcionario,
            String senhaHash) throws SQLException {

        if (funcionario == null) {
            throw new SQLException("Dados do funcionário inválidos.");
        }

        if (senhaHash == null || senhaHash.isBlank()) {
            throw new SQLException(
                "O hash da senha é obrigatório para cadastrar um funcionário."
            );
        }

        String sqlUsuario =
            "INSERT INTO usuario (nome, email, senha_hash) VALUES (?, ?, ?)";

        String sqlFuncionario =
            "INSERT INTO funcionario (id_usuario, cargo, matricula) VALUES (?, ?, ?)";

        try (Connection conexao = Conexao.conectar()) {

            if (conexao == null) {
                throw new SQLException(
                    "Não foi possível conectar ao banco de dados."
                );
            }

            conexao.setAutoCommit(false);

            try {
                int idUsuario;

                try (PreparedStatement stmt = conexao.prepareStatement(
                        sqlUsuario,
                        PreparedStatement.RETURN_GENERATED_KEYS)) {

                    stmt.setString(1, funcionario.getNome());
                    stmt.setString(2, funcionario.getEmail());
                    stmt.setString(3, senhaHash);

                    stmt.executeUpdate();

                    try (ResultSet resultado = stmt.getGeneratedKeys()) {

                        if (resultado.next()) {
                            idUsuario = resultado.getInt(1);
                        } else {
                            throw new SQLException(
                                "Não foi possível obter o ID do funcionário."
                            );
                        }
                    }
                }

                try (PreparedStatement stmt =
                        conexao.prepareStatement(sqlFuncionario)) {

                    stmt.setInt(1, idUsuario);
                    stmt.setString(2, funcionario.getCargo());
                    stmt.setInt(3, funcionario.getMatricula());

                    stmt.executeUpdate();
                }

                conexao.commit();

                return idUsuario;

            } catch (SQLException | RuntimeException e) {
                conexao.rollback();
                throw e;
            }
        }
    }
}
