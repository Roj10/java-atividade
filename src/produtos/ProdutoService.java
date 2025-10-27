package produtos;

import java.util.*;

public class ProdutoService {
    private final Map<Integer, Produto> produtos = new HashMap<>();

    public ProdutoService() {}

    public Produto cadastrar(Produto p) {
        if (p == null) throw new IllegalArgumentException("Dados incompletos: produto nulo");
        if (p.getNome() == null || p.getNome().isBlank()) throw new IllegalArgumentException("Dados incompletos: nome");
        if (p.getPreco() < 0) throw new IllegalArgumentException("Dados em tipo inválido: preco negativo");
        if (p.getEstoque() < 0) throw new IllegalArgumentException("Estoque negativo");
        produtos.put(p.getId(), p);
        return p;
    }

    public Produto editar(int id, String nome, Double preco, Integer estoque) {
        Produto p = produtos.get(id);
        if (p == null) throw new NoSuchElementException("Produto inexistente: " + id);
        if (nome != null && nome.isBlank()) throw new IllegalArgumentException("Dados incompletos: nome");
        if (preco != null && preco < 0) throw new IllegalArgumentException("Dados em tipo inválido: preco negativo");
        if (estoque != null && estoque < 0) throw new IllegalArgumentException("Estoque negativo");
        if (nome != null) p.setNome(nome);
        if (preco != null) p.setPreco(preco);
        if (estoque != null) p.setEstoque(estoque);
        produtos.put(id, p);
        return p;
    }

    public Optional<Produto> buscarPorId(int id) {
        return Optional.ofNullable(produtos.get(id));
    }

    public int consultarEstoque(int id) {
        Produto p = produtos.get(id);
        if (p == null) throw new NoSuchElementException("Produto inexistente: " + id);
        return p.getEstoque();
    }

    public void retirarDoEstoque(int id, int quantidade) {
        Produto p = produtos.get(id);
        if (p == null) throw new NoSuchElementException("Produto inexistente: " + id);
        if (quantidade <= 0) throw new IllegalArgumentException("Quantidade zerada ou negativa");
        if (p.getEstoque() < quantidade) throw new IllegalStateException("Quantidade superior ao estoque");
        p.setEstoque(p.getEstoque() - quantidade);
    }

    public List<Produto> listarTodos() {
        return Collections.unmodifiableList(new ArrayList<>(produtos.values()));
    }
}
