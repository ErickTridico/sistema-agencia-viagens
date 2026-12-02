
package main.dao;

import main.Reserva;
import main.Conexao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Date;
import java.util.HashMap;
import java.util.Map;

public class ReservaDAO {

    public int cadastrarReserva(Reserva reserva, int idCliente, int idPacote)
            throws SQLException {

        String sqlVaga = "UPDATE pacote_viagem "
                       + "SET vagas_disponiveis = vagas_disponiveis - 1 "
                       + "WHERE id_pacote = ? AND vagas_disponiveis > 0";

        String sqlReserva = "INSERT INTO reserva "
                          + "(data, status, id_cliente, id_pacote) "
                          + "VALUES (?, ?, ?, ?)";

        try (Connection conexao = Conexao.conectar()) {

            if (conexao == null) {
                throw new SQLException("Não foi possível conectar ao banco de dados.");
            }

            conexao.setAutoCommit(false);

            try {
                expirarReservasVencidas(conexao, idPacote);

                try (PreparedStatement stmt = conexao.prepareStatement(sqlVaga)) {
                    stmt.setInt(1, idPacote);

                    if (stmt.executeUpdate() == 0) {
                        throw new SQLException(
                            "Não há vagas disponíveis para este pacote."
                        );
                    }
                }

                int codigo;

                try (PreparedStatement stmt = conexao.prepareStatement(
                        sqlReserva, PreparedStatement.RETURN_GENERATED_KEYS)) {

                    stmt.setDate(1, Date.valueOf(reserva.getData()));
                    stmt.setString(2, reserva.getStatus());
                    stmt.setInt(3, idCliente);
                    stmt.setInt(4, idPacote);

                    stmt.executeUpdate();

                    try (ResultSet resultado = stmt.getGeneratedKeys()) {
                        if (resultado.next()) {
                            codigo = resultado.getInt(1);
                        } else {
                            throw new SQLException(
                                "Não foi possível obter o código da reserva."
                            );
                        }
                    }
                }

                conexao.commit();
                return codigo;

            } catch (SQLException | RuntimeException e) {
                conexao.rollback();
                throw e;
            }
        }
    }

    public boolean confirmarReserva(int codigo) throws SQLException {

        String sql = "SELECT id_pacote, status, "
                   + "(data_criacao <= DATE_SUB(NOW(), INTERVAL 7 DAY)) AS vencida "
                   + "FROM reserva WHERE codigo = ? FOR UPDATE";

        try (Connection conexao = Conexao.conectar()) {

            if (conexao == null) {
                throw new SQLException("Não foi possível conectar ao banco de dados.");
            }

            conexao.setAutoCommit(false);

            try {
                int idPacote;
                String status;
                boolean vencida;

                try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
                    stmt.setInt(1, codigo);

                    try (ResultSet resultado = stmt.executeQuery()) {
                        if (!resultado.next()) {
                            conexao.commit();
                            return false;
                        }

                        idPacote = resultado.getInt("id_pacote");
                        status = resultado.getString("status");
                        vencida = resultado.getBoolean("vencida");
                    }
                }

                if ("Confirmada".equals(status)) {
                    conexao.commit();
                    return true;
                }

                if (!"Pendente".equals(status)) {
                    conexao.commit();
                    return false;
                }

                if (vencida) {
                    atualizarStatus(conexao, codigo, "Expirada");
                    liberarVaga(conexao, idPacote);
                    conexao.commit();
                    return false;
                }

                atualizarStatus(conexao, codigo, "Confirmada");

                conexao.commit();
                return true;

            } catch (SQLException | RuntimeException e) {
                conexao.rollback();
                throw e;
            }
        }
    }

    public boolean cancelarReserva(int codigo) throws SQLException {

        String sql = "SELECT id_pacote, status, "
                   + "(data_criacao <= DATE_SUB(NOW(), INTERVAL 7 DAY)) AS vencida "
                   + "FROM reserva WHERE codigo = ? FOR UPDATE";

        try (Connection conexao = Conexao.conectar()) {

            if (conexao == null) {
                throw new SQLException("Não foi possível conectar ao banco de dados.");
            }

            conexao.setAutoCommit(false);

            try {
                int idPacote;
                String status;
                boolean vencida;

                try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
                    stmt.setInt(1, codigo);

                    try (ResultSet resultado = stmt.executeQuery()) {
                        if (!resultado.next()) {
                            conexao.commit();
                            return false;
                        }

                        idPacote = resultado.getInt("id_pacote");
                        status = resultado.getString("status");
                        vencida = resultado.getBoolean("vencida");
                    }
                }

                if ("Pendente".equals(status) && vencida) {
                    atualizarStatus(conexao, codigo, "Expirada");
                    liberarVaga(conexao, idPacote);
                    conexao.commit();
                    return false;
                }

                if (!"Pendente".equals(status)
                        && !"Confirmada".equals(status)) {
                    conexao.commit();
                    return false;
                }

                int atualizadas = cancelarStatus(conexao, codigo);

                if (atualizadas == 0) {
                    conexao.rollback();
                    return false;
                }

                liberarVaga(conexao, idPacote);

                conexao.commit();
                return true;

            } catch (SQLException | RuntimeException e) {
                conexao.rollback();
                throw e;
            }
        }
    }

    public Reserva consultarReserva(int codigo) throws SQLException {

        expirarReservasVencidas();

        String sql = "SELECT * FROM reserva WHERE codigo = ?";

        try (Connection conexao = Conexao.conectar()) {

            if (conexao == null) {
                throw new SQLException("Não foi possível conectar ao banco de dados.");
            }

            try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
                stmt.setInt(1, codigo);

                try (ResultSet resultado = stmt.executeQuery()) {
                    if (resultado.next()) {
                        return new Reserva(
                            resultado.getInt("codigo"),
                            resultado.getDate("data").toLocalDate(),
                            null,
                            null,
                            resultado.getString("status")
                        );
                    }
                }
            }
        }

        return null;
    }

    public void expirarReservasVencidas() throws SQLException {

        try (Connection conexao = Conexao.conectar()) {

            if (conexao == null) {
                throw new SQLException("Não foi possível conectar ao banco de dados.");
            }

            conexao.setAutoCommit(false);

            try {
                expirarReservasVencidas(conexao, null);
                conexao.commit();

            } catch (SQLException | RuntimeException e) {
                conexao.rollback();
                throw e;
            }
        }
    }

    private void expirarReservasVencidas(Connection conexao, Integer idPacote)
            throws SQLException {

        String sql = "SELECT codigo, id_pacote FROM reserva "
                   + "WHERE status = 'Pendente' "
                   + "AND data_criacao <= DATE_SUB(NOW(), INTERVAL 7 DAY) ";

        if (idPacote != null) {
            sql += "AND id_pacote = ? ";
        }

        sql += "ORDER BY codigo FOR UPDATE";

        Map<Integer, Integer> vagasPorPacote = new HashMap<>();

        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {

            if (idPacote != null) {
                stmt.setInt(1, idPacote);
            }

            try (ResultSet resultado = stmt.executeQuery()) {
                while (resultado.next()) {

                    int codigo = resultado.getInt("codigo");
                    int pacote = resultado.getInt("id_pacote");

                    int atualizadas = atualizarStatus(
                        conexao, codigo, "Expirada"
                    );

                    if (atualizadas > 0) {
                        vagasPorPacote.put(
                            pacote,
                            vagasPorPacote.getOrDefault(pacote, 0) + 1
                        );
                    }
                }
            }
        }

        for (Map.Entry<Integer, Integer> entrada : vagasPorPacote.entrySet()) {
            liberarVagas(
                conexao,
                entrada.getKey(),
                entrada.getValue()
            );
        }
    }

    private int atualizarStatus(Connection conexao, int codigo, String status)
            throws SQLException {

        String sql = "UPDATE reserva SET status = ? "
                   + "WHERE codigo = ? AND status = 'Pendente'";

        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, status);
            stmt.setInt(2, codigo);
            return stmt.executeUpdate();
        }
    }

    private int cancelarStatus(Connection conexao, int codigo)
            throws SQLException {

        String sql = "UPDATE reserva SET status = 'Cancelada' "
                   + "WHERE codigo = ? "
                   + "AND status IN ('Pendente', 'Confirmada')";

        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setInt(1, codigo);
            return stmt.executeUpdate();
        }
    }

    private void liberarVaga(Connection conexao, int idPacote)
            throws SQLException {

        liberarVagas(conexao, idPacote, 1);
    }

    private void liberarVagas(Connection conexao, int idPacote, int quantidade)
            throws SQLException {

        String sql = "UPDATE pacote_viagem "
                   + "SET vagas_disponiveis = LEAST("
                   + "vagas_totais, vagas_disponiveis + ?) "
                   + "WHERE id_pacote = ?";

        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setInt(1, quantidade);
            stmt.setInt(2, idPacote);
            stmt.executeUpdate();
        }
    }
}
