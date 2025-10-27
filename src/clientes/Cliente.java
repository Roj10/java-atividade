package clientes;

public abstract class Cliente {
    private final int id;
    private String nome;
    private String telefone;
    private Categoria categoria = Categoria.BRONZE; // default

    protected Cliente(int id, String nome, String telefone) {
        if (nome == null || nome.isBlank())
            throw new IllegalArgumentException("Dados incompletos: nome");
        this.id = id;
        this.nome = nome;
        this.telefone = telefone;
    }

    public int getId() { return id; }

    public String getNome() { return nome; }

    public void setNomeForEdit(String nome) {
        if (nome == null || nome.isBlank())
            throw new IllegalArgumentException("Dados incompletos: nome");
        this.nome = nome;
    }

    public String getTelefone() { return telefone; }

    public void setTelefone(String telefone) { this.telefone = telefone; }

    public Categoria getCategoria() { return categoria; }

    public void setCategoria(Categoria categoria) {
        if (categoria != null)
            this.categoria = categoria;
    }

    @Override
    public String toString() {
        return "Cliente{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", telefone='" + telefone + '\'' +
                ", categoria=" + categoria +
                '}';
    }
}
