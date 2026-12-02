
package main;

public class PacoteViagem {

    private int id;
    private String destino;
    private int duracaoDias;
    private double preco;
    private Funcionario funcionario;
    private String hospedagem;
    private String vooIda;
    private String vooVolta;

    // Construtor original
    public PacoteViagem(String destino, int duracaoDias, double preco, Funcionario funcionario) {
        this(0, destino, duracaoDias, preco, funcionario,
             "A definir", "A definir", "A definir");
    }

    // Construtor com informações da viagem
    public PacoteViagem(String destino, int duracaoDias, double preco,
                        Funcionario funcionario, String hospedagem,
                        String vooIda, String vooVolta) {

        this(0, destino, duracaoDias, preco, funcionario,
             hospedagem, vooIda, vooVolta);
    }

    // Construtor completo, incluindo ID
    public PacoteViagem(int id, String destino, int duracaoDias, double preco,
                        Funcionario funcionario, String hospedagem,
                        String vooIda, String vooVolta) {

        this.id = id;
        this.destino = destino;
        this.duracaoDias = duracaoDias;
        this.preco = preco;
        this.funcionario = funcionario;
        this.hospedagem = hospedagem;
        this.vooIda = vooIda;
        this.vooVolta = vooVolta;
    }

    public double calcularPreco() {
        return preco;
    }

    public void exibirDetalhes() {
        System.out.println("ID: " + id);
        System.out.println("Destino: " + destino);
        System.out.println("Duracao: " + duracaoDias + " dias");
        System.out.println("Preco: R$ " + preco);
        System.out.println("Hospedagem: " + hospedagem);
        System.out.println("Voo de ida: " + vooIda);
        System.out.println("Voo de volta: " + vooVolta);
    }

    public int getId() {
        return id;
    }

    public String getDestino() {
        return destino;
    }

    public int getDuracaoDias() {
        return duracaoDias;
    }

    public double getPreco() {
        return preco;
    }

    public Funcionario getFuncionario() {
        return funcionario;
    }

    public String getHospedagem() {
        return hospedagem;
    }

    public String getVooIda() {
        return vooIda;
    }

    public String getVooVolta() {
        return vooVolta;
    }
}
