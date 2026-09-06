public class Produto {
    private int id;
    private String nome;
    private int quantidade;
    private double preco;

    public Produto(double preco, int quantidade, String nome, int id) {
        this.preco = preco;
        this.quantidade = quantidade;
        this.nome = nome;
        this.id = id;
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

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    @Override
    public String toString() {
        return String.format("[ID: %03d] | %-20s | Preço: R$ %8.2f | Qtd: %4d UN",
                this.id,
                this.nome,
                this.preco,
                this.quantidade);
    }
}
