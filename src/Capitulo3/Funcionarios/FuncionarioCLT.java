package Capitulo3.Funcionarios;

public class FuncionarioCLT  extends Funcionario {
    private double salarioMensal;


    public FuncionarioCLT(double salarioMensal) {
        this.salarioMensal = salarioMensal;
    }

    @Override
    public double calculSalar() {
     return salarioMensal;
    }
}
