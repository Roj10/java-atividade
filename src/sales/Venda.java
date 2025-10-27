package sales;

import clientes.Cliente;
import java.time.LocalDateTime;
import java.util.*;

public class Venda {
    private final int id;
    private final LocalDateTime dataHora;
    private Cliente cliente; // optional
    private final List<ItemVenda> itens = new ArrayList<>();
    private double descontoAplicado = 0.0;
    private double valorTotal = 0.0;

    public Venda(int id, LocalDateTime dataHora, Cliente cliente) {
        this.id = id;
        this.dataHora = dataHora != null ? dataHora : LocalDateTime.now();
        this.cliente = cliente;
    }

    public int getId() { return id; }
    public LocalDateTime getDataHora() { return dataHora; }
    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente cliente) { this.cliente = cliente; }
    public List<ItemVenda> getItens() { return Collections.unmodifiableList(itens); }

    public void adicionarItem(ItemVenda item) {
        Objects.requireNonNull(item);
        for (ItemVenda iv : itens) {
            if (iv.getId() == item.getId()) {
                iv.setQuantidade(iv.getQuantidade() + item.getQuantidade());
                return;
            }
        }
        itens.add(item);
    }

    public boolean removerItemPorId(int id) {
        return itens.removeIf(i -> i.getId() == id);
    }

    public double calcularValorBruto() {
        return itens.stream().mapToDouble(ItemVenda::total).sum();
    }

    public void aplicarDesconto(double desconto) {
        double bruto = calcularValorBruto();
        if (desconto < 0) desconto = 0;
        if (desconto > bruto) desconto = bruto;
        this.descontoAplicado = desconto;
        this.valorTotal = bruto - descontoAplicado;
    }

    public double getDescontoAplicado() { return descontoAplicado; }
    public double getValorTotal() { return valorTotal; }

    @Override
    public String toString() {
        return "Venda{" +
                "id=" + id +
                ", dataHora=" + dataHora +
                ", cliente=" + (cliente != null ? cliente.getNome() : "sem cadastro") +
                ", itens=" + itens +
                ", descontoAplicado=" + descontoAplicado +
                ", valorTotal=" + valorTotal +
                '}';
    }
}
