package clientes;

public class ClientePessoaFisica extends Cliente {
    private final String cpf;

    public ClientePessoaFisica(int id, String nome, String telefone, String cpf) {
        super(id, nome, telefone);
        if (cpf == null || cpf.isBlank()) throw new IllegalArgumentException("Dados incompletos: cpf");
        this.cpf = cpf;
    }

    public String getCpf() { return cpf; }

    @Override
    public String toString() {
        return super.toString().replace("}", ", cpf='" + cpf + "'}");
    }
}
