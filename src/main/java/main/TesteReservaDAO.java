
package main;

import main.dao.ReservaDAO;
import java.sql.SQLException;

public class TesteReservaDAO {

    public static void main(String[] args) {

        ReservaDAO reservaDAO = new ReservaDAO();

        try {
            boolean resultado = reservaDAO.cancelarReserva(7);

            if (resultado) {
                System.out.println("Reserva cancelada com sucesso!");
            } else {
                System.out.println("Reserva não encontrada ou já cancelada.");
            }

        } catch (SQLException e) {
            System.out.println("Erro ao cancelar reserva:");
            e.printStackTrace();
        }
    }
}
