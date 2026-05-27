package Capitulo3.Funcionarios;

public class FuncionarioPJ  extends Funcionario {

    private double valorHora;
    private int horasTrabalhadas;

    public FuncionarioPJ(double valorHora, int horasTrabalhadas) {
        this.valorHora = valorHora;
        this.horasTrabalhadas = horasTrabalhadas;
    }

    @Override
    public double calculSalar() {
        return valorHora * horasTrabalhadas;
    }
}
