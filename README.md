# MVP Market — Sistema de Vendas em Java

# Feito por: Renan e Eliot

## Descrição do Projeto
O **MVP Market** é um sistema desenvolvido em **Java** aplicando os conceitos de **Programação Orientada a Objetos (POO)**.  
O objetivo é simular as principais operações de um **sistema de vendas**, incluindo:

- Cadastro e controle de **produtos**;
- Registro de **vendas** e **itens vendidos**;
- Aplicação de **descontos de fidelidade**;
- Controle de **estoque** e **custos médios**;
- Uso de **serviços** (`SalesService`) para gerenciar regras de negócio.

O projeto é modularizado em pacotes como:
- `produtos` → contém a classe `Produto`, que representa os produtos do sistema;
- `sales` → contém classes relacionadas a vendas (`Sale`, `SalesItem`, `SalesService`, `DiscountFidelity`);
- `clientes` (se houver) → representa clientes e seus dados.

---

## Estrutura das Classes Principais

### `Produto`
Representa um item à venda.  
Possui atributos como `id`, `nome`, `preco`, `custoMedio`, `estoque`, e `codigoBarras`.  
Inclui validações para garantir integridade dos dados, como evitar preços e estoques negativos.

Exemplo de uso:
```java
Produto p = new Produto(1, "Arroz 5kg", "7891234567890", 25.90, 18.50, 100);
System.out.println(p);
