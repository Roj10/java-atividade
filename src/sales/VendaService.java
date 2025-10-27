package sales;

import clientes.Cliente;
import clientes.ClienteService;
import produtos.Produto;
import produtos.ProdutoService;

import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

public class VendaService {
    private final ProdutoService produtoService;
    private final ClienteService clienteService;
    private final List<Venda> vendas = new ArrayList<>();
    private final AtomicInteger seq = new AtomicInteger(1);

    public VendaService(ProdutoService produtoService, ClienteService clienteService) {
        this.produtoService = Objects.requireNonNull(produtoService);
        this.clienteService = clienteService; // optional
    }

    public Venda registrarVenda(List<ItemVenda> itens, Cliente cliente) {
        if (itens == null || itens.isEmpty()) throw new IllegalArgumentException("Venda deve ter pelo menos 1 item");

        // valida cada item: quantidade > 0, produto existe e estoque suficiente
        for (ItemVenda item : itens) {
            if (item.getQuantidade() <= 0) throw new IllegalArgumentException("Quantidade zerada ou negativa para produto id=" + item.getId());
            Optional<Produto> pOpt = produtoService.buscarPorId(item.getId());
            if (pOpt.isEmpty()) throw new NoSuchElementException("Produto inexistente: " + item.getId());
            Produto p = pOpt.get();
            if (p.getEstoque() < item.getQuantidade()) throw new IllegalStateException("Quantidade superior ao estoque para produto id=" + item.getId());
        }

        // se cliente informado, deve existir no serviço
        if (cliente != null && clienteService != null) {
            Optional<Cliente> copt = clienteService.buscarPorId(cliente.getId());
            if (copt.isEmpty()) throw new NoSuchElementException("Cliente inexistente: " + cliente.getId());
        }

        Venda venda = new Venda(seq.getAndIncrement(), LocalDateTime.now(), cliente);
        itens.forEach(venda::adicionarItem);

        double bruto = venda.calcularValorBruto();
        double desconto = cliente != null ? DescontoFidelidade.calcularDesconto(cliente, bruto) : 0.0;
        venda.aplicarDesconto(desconto);

        // deduzir estoque
        for (ItemVenda item : itens) {
            produtoService.retirarDoEstoque(item.getId(), item.getQuantidade());
        }

        // atualizar cliente no serviço (registro simples)
        if (cliente != null && clienteService != null) {
            clienteService.registrarCompra(cliente, venda.getValorTotal());
        }

        vendas.add(venda);
        return venda;
    }

    public Optional<Venda> buscarPorId(int id) {
        return vendas.stream().filter(v -> v.getId() == id).findFirst();
    }

    public List<Venda> listarVendas() {
        return Collections.unmodifiableList(vendas);
    }
}
