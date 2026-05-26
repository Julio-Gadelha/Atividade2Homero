package Capitulo1.Produto;

public class TestProduto {
    public static void main(String[] args) {


        Produto produto = new Produto("Notebook", 3500.0, 10);

        System.out.println("Antes da alteração:");
        produto.mostrarProduto();


        produto.setPreco(4000.0);
        produto.setQuantidadeEstoque(15);

        System.out.println("\nDepois da alteração:");
        produto.mostrarProduto();
    }
}
