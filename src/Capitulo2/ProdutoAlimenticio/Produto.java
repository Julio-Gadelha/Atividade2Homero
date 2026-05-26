package Capitulo2.ProdutoAlimenticio;

public class Produto {
    private String nome;
    private double preco;

    public void mostrarProduto() {
        System.out.println("Produto: " + nome);
        System.out.println("Preço: " + preco);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }
}
