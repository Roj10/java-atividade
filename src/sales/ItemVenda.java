package sales;

public class ItemVenda {
    private final int id;
    private final String nome;
    private int quantidade;
    private double precoUnitario;

    public ItemVenda(int id, String nome, int quantidade, double precoUnitario) {
        if (nome == null) throw new IllegalArgumentException("nome obrigatório");
        if (quantidade < 0) throw new IllegalArgumentException("quantidade negativa");
        if (precoUnitario < 0) throw new IllegalArgumentException("preço negativo");
        this.id = id;
        this.nome = nome;
        this.quantidade = quantidade;
        this.precoUnitario = precoUnitario;
    }

    public int getId() { return id; }
    public String getNome() { return nome; }
    public int getQuantidade() { return quantidade; }
    public void setQuantidade(int quantidade) { this.quantidade = quantidade; }
    public double getPrecoUnitario() { return precoUnitario; }
    public void setPrecoUnitario(double precoUnitario) { this.precoUnitario = precoUnitario; }
    public double total() { return precoUnitario * quantidade; }

    @Override
    public String toString() {
        return "ItemVenda{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", quantidade=" + quantidade +
                ", precoUnitario=" + precoUnitario +
                '}';
    }
}
