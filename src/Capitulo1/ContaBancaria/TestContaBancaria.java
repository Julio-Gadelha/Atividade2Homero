package Capitulo1.ContaBancaria;

public class TestContaBancaria {
    public static void main(String[] args) {
        ContaBancaria contaBancaria = new ContaBancaria();
        contaBancaria.setNumero(86);
        contaBancaria.setTitular("picpay");
        contaBancaria.depositar(500);
        contaBancaria.sacar(400);
        System.out.println(contaBancaria);
    }
}
