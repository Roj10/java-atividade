package app;

import clientes.*;
import produtos.*;
import sales.*;

import java.util.List;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ProdutoService produtoService = new ProdutoService();
        ClienteService clienteService = new ClienteService();
        VendaService vendaService = new VendaService(produtoService, clienteService);

        // cadastrar produtos
        produtoService.cadastrar(new Produto(1, "Arroz 5kg", "789", 25.0, 18.0, 10));
        produtoService.cadastrar(new Produto(2, "Feijão 1kg", "456", 8.0, 5.0, 20));
        produtoService.cadastrar(new Produto(3, "Macarrão 500g", "123", 5.0, 3.0, 15));

        // cadastrar clientes
        Cliente c1 = new ClientePessoaFisica(1, "Maria", "99999-0000", "123.456.789-00");
        clienteService.cadastrar(c1);
        Cliente c2 = new ClientePessoaJuridica(2, "Condominio A", "88888-0000", "12.345.678/0001-00");
        clienteService.cadastrar(c2);

        // criar itens de venda (id deve corresponder ao produto id)
        List<ItemVenda> itens = new ArrayList<>();
        itens.add(new ItemVenda(1, "Arroz 5kg", 2, 25.0));
        itens.add(new ItemVenda(2, "Feijão 1kg", 1, 8.0));

        // registrar venda para cliente cadastrado
        Venda venda1 = vendaService.registrarVenda(itens, c1);
        System.out.println("Venda registrada: " + venda1);
        System.out.println("Estoque pós-venda: ");
        produtoService.listarTodos().forEach(System.out::println);
        System.out.println("Cliente após compra: " + c1);

        // venda sem cliente (opcional cpf/cnpj)
        List<ItemVenda> itens2 = new ArrayList<>();
        itens2.add(new ItemVenda(3, "Macarrão 500g", 3, 5.0));
        Venda venda2 = vendaService.registrarVenda(itens2, null);
        System.out.println("Venda (sem cadastro) registrada: " + venda2);

        System.out.println("Todas as vendas: " + vendaService.listarVendas());
    }
}
