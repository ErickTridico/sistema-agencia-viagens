
package main.dao;

import main.Reserva;
import main.Conexao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Date;

public class ReservaDAO {

    public int cadastrarReserva(Reserva reserva, int idCliente, int idPacote)
            throws SQLException {

        String sql = "INSERT INTO reserva "
                   + "(data, status, id_cliente, id_pacote) "
                   + "VALUES (?, ?, ?, ?)";

        try (Connection conexao = Conexao.conectar()) {

            if (conexao == null) {
                throw new SQLException("Não foi possível conectar ao banco de dados.");
            }

            try (PreparedStatement stmt = conexao.prepareStatement(
                    sql, PreparedStatement.RETURN_GENERATED_KEYS)) {

                stmt.setDate(1, Date.valueOf(reserva.getData()));
                stmt.setString(2, reserva.getStatus());
                stmt.setInt(3, idCliente);
                stmt.setInt(4, idPacote);

                stmt.executeUpdate();

                try (ResultSet resultado = stmt.getGeneratedKeys()) {

                    if (resultado.next()) {
                        return resultado.getInt(1);
                    } else {
                        throw new SQLException("Não foi possível obter o código da reserva.");
                    }
                }
            }
        }
    }

    public boolean confirmarReserva(int codigo) throws SQLException {

        String sql = "UPDATE reserva SET status = 'Confirmada' "
                   + "WHERE codigo = ? AND status <> 'Cancelada'";

        try (Connection conexao = Conexao.conectar()) {

            if (conexao == null) {
                throw new SQLException("Não foi possível conectar ao banco de dados.");
            }

            try (PreparedStatement stmt = conexao.prepareStatement(sql)) {

                stmt.setInt(1, codigo);
                return stmt.executeUpdate() > 0;
            }
        }
    }

    public boolean cancelarReserva(int codigo) throws SQLException {

        String sql = "UPDATE reserva SET status = 'Cancelada' "
                   + "WHERE codigo = ? AND status <> 'Cancelada'";

        try (Connection conexao = Conexao.conectar()) {

            if (conexao == null) {
                throw new SQLException("Não foi possível conectar ao banco de dados.");
            }

            try (PreparedStatement stmt = conexao.prepareStatement(sql)) {

                stmt.setInt(1, codigo);
                return stmt.executeUpdate() > 0;
            }
        }
    }

    public Reserva consultarReserva(int codigo) throws SQLException {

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
}
