package test;

import dominio.Produto;

public class ProdutoTest01 {
    public static void main(String[] args) {
        Produto produto1 = new Produto();
        produto1.setNome("Celular");
        produto1.setPreco(1500.0);
        produto1.setQuantidade(4);

        Produto produto2 = new Produto();
        produto2.setNome("Notebook");
        produto2.setPreco(3500.0);
        produto2.setQuantidade(2);

        Produto produto3 = new Produto();
        produto3.setNome("TV");
        produto3.setPreco(2000.0);
        produto3.setQuantidade(3);

        System.out.println("========== PRODUTO 1 ==========");
        System.out.println("Nome: " + produto1.getNome());
        System.out.println("Preço: R$ " + produto1.getPreco());
        System.out.println("Quantidade: " + produto1.getQuantidade());
        System.out.println("Valor do estoque: R$ " + produto1.calcularValorEstoque());

        System.out.println();
        System.out.println("========== PRODUTO 2 ==========");
        System.out.println("Nome: " + produto2.getNome());
        System.out.println("Preço: R$ " + produto2.getPreco());
        System.out.println("Quantidade: " + produto2.getQuantidade());
        System.out.println("Valor do estoque: R$ " + produto2.calcularValorEstoque());

        System.out.println();
        System.out.println("========== PRODUTO 3 ==========");
        System.out.println("Nome: " + produto3.getNome());
        System.out.println("Preço: R$ " + produto3.getPreco());
        System.out.println("Quantidade: " + produto3.getQuantidade());
        System.out.println("Valor do estoque: R$ " + produto3.calcularValorEstoque());

        // Testando o encapsulamento (valores inválidos são recusados)
        System.out.println();
        produto1.setPreco(-500);
        produto2.setQuantidade(-10);

        // produto1.preco = 500;  // NÃO COMPILA: preco é private

        // Desafio extra
        System.out.println();
        produto1.adicionarEstoque(3);
        System.out.println("Quantidade do Celular depois de adicionar 3: " + produto1.getQuantidade());
    }
}
