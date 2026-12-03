
package main.servlet;

import java.sql.SQLException;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;

import main.dao.ReservaDAO;

@WebListener
public class ReservaExpiracaoListener implements ServletContextListener {

    private ScheduledExecutorService agendador;

    @Override
    public void contextInitialized(ServletContextEvent evento) {

        agendador = Executors.newSingleThreadScheduledExecutor(runnable -> {
            Thread thread = new Thread(runnable, "ExpiracaoReservas");
            thread.setDaemon(true);
            return thread;
        });

        agendador.scheduleAtFixedRate(() -> {

            try {
                ReservaDAO dao = new ReservaDAO();
                dao.expirarReservasVencidas();

                System.out.println(
                    "Verificação de reservas expiradas realizada."
                );

            } catch (SQLException | RuntimeException e) {

                System.err.println(
                    "Erro ao verificar reservas expiradas:"
                );

                e.printStackTrace();
            }

        }, 1, 1, TimeUnit.MINUTES);

        System.out.println("Agendador de expiração de reservas iniciado.");
    }

    @Override
    public void contextDestroyed(ServletContextEvent evento) {

        if (agendador != null) {
            agendador.shutdownNow();
        }

        System.out.println("Agendador de expiração de reservas encerrado.");
    }
}
