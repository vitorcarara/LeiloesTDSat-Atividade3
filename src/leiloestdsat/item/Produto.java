package leiloestdsat.item;

public class Produto {
    private int id;
    private String nome;
    private double preco;
    private String status;

    public Produto() {}

    public Produto(int id, String nome, double preco, String status) {
        this.id = id;
        this.nome = nome;
        this.preco = preco;
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return nome + " - R$" + preco + " [" + status + "]";
    }
}