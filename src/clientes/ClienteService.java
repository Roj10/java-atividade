package clientes;

import java.util.*;

public class ClienteService {
    private final Map<Integer, Cliente> clientes = new HashMap<>();

    public ClienteService() {}

    public Cliente cadastrar(Cliente cliente) {
        if (cliente == null) throw new IllegalArgumentException("Dados incompletos: cliente nulo");
        if (cliente.getNome() == null || cliente.getNome().isBlank()) throw new IllegalArgumentException("Dados incompletos: nome");
        clientes.put(cliente.getId(), cliente);
        return cliente;
    }

    public Optional<Cliente> buscarPorId(int id) {
        return Optional.ofNullable(clientes.get(id));
    }

    public Cliente editar(int id, String nome, String telefone) {
        Cliente c = clientes.get(id);
        if (c == null) throw new NoSuchElementException("Cliente inexistente: " + id);
        if (nome != null && nome.isBlank()) throw new IllegalArgumentException("Dados incompletos: nome");
        if (nome != null) c.setNomeForEdit(nome);
        if (telefone != null) c.setTelefone(telefone);
        clientes.put(id, c);
        return c;
    }

    public void registrarCompra(Cliente cliente, double valor) {
        if (cliente == null) throw new IllegalArgumentException("Cliente inexistente");
        if (valor < 0) return;
        if (valor >= 500) cliente.setCategoria(Categoria.PLATINA);
        else if (valor >= 200) cliente.setCategoria(Categoria.OURO);
        else if (valor >= 100) cliente.setCategoria(Categoria.PRATA);
        else cliente.setCategoria(Categoria.BRONZE);
        clientes.put(cliente.getId(), cliente);
    }

    public List<Cliente> listarTodos() {
        return Collections.unmodifiableList(new ArrayList<>(clientes.values()));
    }
}
