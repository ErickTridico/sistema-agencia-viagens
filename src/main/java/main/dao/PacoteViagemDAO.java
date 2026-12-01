
package main.dao;

import main.PacoteViagem;
import main.Conexao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class PacoteViagemDAO {

    public int cadastrarPacote(PacoteViagem pacote, int idFuncionario) throws SQLException {

        String sql = "INSERT INTO pacote_viagem "
                   + "(destino, duracao_dias, preco, id_funcionario) "
                   + "VALUES (?, ?, ?, ?)";

        try (Connection conexao = Conexao.conectar()) {

            if (conexao == null) {
                throw new SQLException("Não foi possível conectar ao banco de dados.");
            }

            try (PreparedStatement stmt = conexao.prepareStatement(
                    sql, PreparedStatement.RETURN_GENERATED_KEYS)) {

                stmt.setString(1, pacote.getDestino());
                stmt.setInt(2, pacote.getDuracaoDias());
                stmt.setDouble(3, pacote.getPreco());
                stmt.setInt(4, idFuncionario);

                stmt.executeUpdate();

                try (ResultSet resultado = stmt.getGeneratedKeys()) {

                    if (resultado.next()) {
                        return resultado.getInt(1);
                    } else {
                        throw new SQLException("Não foi possível obter o ID do pacote.");
                    }
                }
            }
        }
    }

    public ArrayList<PacoteViagem> listarPacotes() throws SQLException {

        ArrayList<PacoteViagem> pacotes = new ArrayList<>();

        String sql = "SELECT destino, duracao_dias, preco "
                   + "FROM pacote_viagem ORDER BY id_pacote";

        try (Connection conexao = Conexao.conectar()) {

            if (conexao == null) {
                throw new SQLException("Não foi possível conectar ao banco de dados.");
            }

            try (PreparedStatement stmt = conexao.prepareStatement(sql);
                 ResultSet resultado = stmt.executeQuery()) {

                while (resultado.next()) {

                    PacoteViagem pacote = new PacoteViagem(
                        resultado.getString("destino"),
                        resultado.getInt("duracao_dias"),
                        resultado.getDouble("preco"),
                        null
                    );

                    pacotes.add(pacote);
                }
            }
        }

        return pacotes;
    }
}
