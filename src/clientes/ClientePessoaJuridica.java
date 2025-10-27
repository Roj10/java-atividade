package clientes;

public class ClientePessoaJuridica extends Cliente {
    private final String cnpj;

    public ClientePessoaJuridica(int id, String nome, String telefone, String cnpj) {
        super(id, nome, telefone);
        if (cnpj == null || cnpj.isBlank()) throw new IllegalArgumentException("Dados incompletos: cnpj");
        this.cnpj = cnpj;
    }

    public String getCnpj() { return cnpj; }

    @Override
    public String toString() {
        return super.toString().replace("}", ", cnpj='" + cnpj + "'}");
    }
}
