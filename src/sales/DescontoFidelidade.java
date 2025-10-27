package sales;

import clientes.Categoria;
import clientes.Cliente;

public final class DescontoFidelidade {

    private DescontoFidelidade() {}

    public static double percentualPorCategoria(Categoria categoria) {
        if (categoria == null) return 0.0;
        return switch (categoria) {
            case BRONZE -> 0.00;
            case PRATA  -> 0.05;
            case OURO   -> 0.10;
            case PLATINA-> 0.15;
        };
    }

    public static double calcularDesconto(Cliente cliente, double valorBruto) {
        if (cliente == null) return 0.0;
        double percentual = percentualPorCategoria(cliente.getCategoria());
        if (valorBruto <= 0 || percentual <= 0) return 0.0;
        return valorBruto * percentual;
    }
}
