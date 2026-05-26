package Capitulo2.ProdutoAlimenticio;

import java.time.LocalDate;

public class TestProduto {
    public static void main(String[] args) {

        ProdutoAlimenticio produto = new ProdutoAlimenticio();

        produto.setNome("Leite");
        produto.setPreco(8.50);
        produto.dataValidade = LocalDate.of(2025, 5, 1);

        produto.mostrarProduto();

        if (produto.estaVencido()) {
            System.out.println("Produto vencido");
        } else {
            System.out.println("Produto válido");
        }
    }
}
