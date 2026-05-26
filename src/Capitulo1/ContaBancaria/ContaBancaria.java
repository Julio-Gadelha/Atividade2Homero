package Capitulo1.ContaBancaria;

public class ContaBancaria {
    private int numero;
    private String titular;
    private double saldo;

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }
   public double depositar( double deposito){
        if(deposito <0){
            System.out.println("Valor a baixo");
        }
        double saldoFinal = saldo += deposito;
        return saldoFinal;
   }

    public double sacar( double sacar){
        if(sacar <0){
            System.out.println("Valor a baixo,tente novamente");
        }
        double saldoFinal = saldo -= sacar;
        return saldoFinal;
    }

    @Override
    public String toString() {
        return "ContaBancaria{" +
                "numero=" + numero +
                ", titular='" + titular + '\'' +
                ", saldo=" + saldo +
                '}';
    }
}
