package produtos;

public class Produto {
    private final int id;
    private String nome;
    private final String codigoBarras;
    private double preco;
    private double custoMedio;
    private int estoque;

    public Produto(int id, String nome, String codigoBarras, double preco, double custoMedio, int estoque) {
        if (nome == null || nome.isBlank())
            throw new IllegalArgumentException("Dados incompletos: nome");
        if (preco < 0)
            throw new IllegalArgumentException("Dados em tipo inválido: preco negativo");
        if (estoque < 0)
            throw new IllegalArgumentException("Estoque negativo");
        this.id = id;
        this.nome = nome;
        this.codigoBarras = codigoBarras;
        this.preco = preco;
        this.custoMedio = custoMedio;
        this.estoque = estoque;
    }

    public int getId() { return id; }
    public String getNome() { return nome; }
    public void setNome(String nome) {
        if (nome == null || nome.isBlank())
            throw new IllegalArgumentException("Dados incompletos: nome");
        this.nome = nome;
    }
    public String getCodigoBarras() { return codigoBarras; }
    public double getPreco() { return preco; }
    public void setPreco(double preco) {
        if (preco < 0)
            throw new IllegalArgumentException("Dados em tipo inválido: preco negativo");
        this.preco = preco;
    }
    public double getCustoMedio() { return custoMedio; }
    public void setCustoMedio(double custoMedio) { this.custoMedio = custoMedio; }
    public int getEstoque() { return estoque; }
    public void setEstoque(int estoque) {
        if (estoque < 0)
            throw new IllegalArgumentException("Estoque negativo");
        this.estoque = estoque;
    }

    @Override
    public String toString() {
        return "Produto{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", preco=" + preco +
                ", estoque=" + estoque +
                '}';
    }
}
