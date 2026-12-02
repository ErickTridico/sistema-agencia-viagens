
package main.dao;

import java.security.GeneralSecurityException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import main.Conexao;
import main.Funcionario;
import main.util.SenhaUtil;

public class AutenticacaoDAO {

    public Funcionario autenticar(String email, char[] senha)
            throws SQLException, GeneralSecurityException {

        String sql = """
            SELECT u.nome, u.email, u.senha_hash,
                   f.cargo, f.matricula
            FROM usuario u
            INNER JOIN funcionario f
                ON u.id_usuario = f.id_usuario
            WHERE u.email = ?
            """;

        try (Connection conexao = Conexao.conectar()) {

            if (conexao == null) {
                throw new SQLException(
                    "Não foi possível conectar ao banco de dados."
                );
            }

            try (PreparedStatement stmt = conexao.prepareStatement(sql)) {

                stmt.setString(1, email);

                try (ResultSet resultado = stmt.executeQuery()) {

                    if (!resultado.next()) {
                        return null;
                    }

                    String hashArmazenado =
                        resultado.getString("senha_hash");

                    boolean senhaValida;

                    try {
                        senhaValida = SenhaUtil.verificarSenha(
                            senha,
                            hashArmazenado
                        );
                    } catch (IllegalArgumentException e) {
                        return null;
                    }

                    if (!senhaValida) {
                        return null;
                    }

                    return new Funcionario(
                        resultado.getString("nome"),
                        resultado.getString("email"),
                        resultado.getString("cargo"),
                        resultado.getInt("matricula")
                    );
                }
            }
        }
    }
}
