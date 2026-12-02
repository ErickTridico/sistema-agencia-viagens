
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
                   + "(destino, duracao_dias, preco, id_funcionario, hospedagem, "
                   + "voo_ida, voo_volta, vagas_totais, vagas_disponiveis) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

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
                stmt.setString(5, pacote.getHospedagem());
                stmt.setString(6, pacote.getVooIda());
                stmt.setString(7, pacote.getVooVolta());
                stmt.setInt(8, pacote.getVagasTotais());
                stmt.setInt(9, pacote.getVagasDisponiveis());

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

        String sql = "SELECT * FROM pacote_viagem ORDER BY id_pacote";

        try (Connection conexao = Conexao.conectar()) {

            if (conexao == null) {
                throw new SQLException("Não foi possível conectar ao banco de dados.");
            }

            try (PreparedStatement stmt = conexao.prepareStatement(sql);
                 ResultSet resultado = stmt.executeQuery()) {

                while (resultado.next()) {

                    PacoteViagem pacote = new PacoteViagem(
                        resultado.getInt("id_pacote"),
                        resultado.getString("destino"),
                        resultado.getInt("duracao_dias"),
                        resultado.getDouble("preco"),
                        null,
                        resultado.getString("hospedagem"),
                        resultado.getString("voo_ida"),
                        resultado.getString("voo_volta"),
                        resultado.getInt("vagas_totais"),
                        resultado.getInt("vagas_disponiveis")
                    );

                    pacotes.add(pacote);
                }
            }
        }

        return pacotes;
    }

    public PacoteViagem buscarPacotePorId(int id) throws SQLException {

        String sql = "SELECT * FROM pacote_viagem WHERE id_pacote = ?";

        try (Connection conexao = Conexao.conectar()) {

            if (conexao == null) {
                throw new SQLException("Não foi possível conectar ao banco de dados.");
            }

            try (PreparedStatement stmt = conexao.prepareStatement(sql)) {

                stmt.setInt(1, id);

                try (ResultSet resultado = stmt.executeQuery()) {

                    if (resultado.next()) {

                        return new PacoteViagem(
                            resultado.getInt("id_pacote"),
                            resultado.getString("destino"),
                            resultado.getInt("duracao_dias"),
                            resultado.getDouble("preco"),
                            null,
                            resultado.getString("hospedagem"),
                            resultado.getString("voo_ida"),
                            resultado.getString("voo_volta"),
                            resultado.getInt("vagas_totais"),
                            resultado.getInt("vagas_disponiveis")
                        );
                    }
                }
            }
        }

        return null;
    }

    public ArrayList<PacoteViagem> pesquisarPacotesPorDestino(String destino) throws SQLException {

        ArrayList<PacoteViagem> pacotes = new ArrayList<>();

        String sql = "SELECT * FROM pacote_viagem "
                   + "WHERE LOWER(destino) LIKE LOWER(?) "
                   + "ORDER BY id_pacote";

        try (Connection conexao = Conexao.conectar()) {

            if (conexao == null) {
                throw new SQLException("Não foi possível conectar ao banco de dados.");
            }

            try (PreparedStatement stmt = conexao.prepareStatement(sql)) {

                stmt.setString(1, "%" + destino.trim() + "%");

                try (ResultSet resultado = stmt.executeQuery()) {

                    while (resultado.next()) {

                        PacoteViagem pacote = new PacoteViagem(
                            resultado.getInt("id_pacote"),
                            resultado.getString("destino"),
                            resultado.getInt("duracao_dias"),
                            resultado.getDouble("preco"),
                            null,
                            resultado.getString("hospedagem"),
                            resultado.getString("voo_ida"),
                            resultado.getString("voo_volta"),
                            resultado.getInt("vagas_totais"),
                            resultado.getInt("vagas_disponiveis")
                        );

                        pacotes.add(pacote);
                    }
                }
            }
        }

        return pacotes;
    }
}
