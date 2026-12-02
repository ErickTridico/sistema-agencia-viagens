
package main;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class Reserva {

    private int codigo;
    private LocalDate data;
    private String status;
    private Cliente cliente;
    private PacoteViagem pacote;
    private LocalDateTime dataCriacao;

    public Reserva(int codigo, LocalDate data, Cliente cliente,
            PacoteViagem pacote) {

        this.codigo = codigo;
        this.data = data;
        this.cliente = cliente;
        this.pacote = pacote;
        this.status = "Pendente";
    }

    public Reserva(int codigo, LocalDate data, Cliente cliente,
            PacoteViagem pacote, String status) {

        this.codigo = codigo;
        this.data = data;
        this.cliente = cliente;
        this.pacote = pacote;
        this.status = status;
    }

    public Reserva(int codigo, LocalDate data, Cliente cliente,
            PacoteViagem pacote, String status,
            LocalDateTime dataCriacao) {

        this.codigo = codigo;
        this.data = data;
        this.cliente = cliente;
        this.pacote = pacote;
        this.status = status;
        this.dataCriacao = dataCriacao;
    }

    public void confirmar() {
        if (!status.equals("Cancelada")) {
            status = "Confirmada";
        }
    }

    public void cancelar() {
        if (!status.equals("Cancelada")) {
            status = "Cancelada";
        }
    }

    public int getCodigo() {
        return codigo;
    }

    public LocalDate getData() {
        return data;
    }

    public String getStatus() {
        return status;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public PacoteViagem getPacote() {
        return pacote;
    }

    public LocalDateTime getDataCriacao() {
        return dataCriacao;
    }
}
