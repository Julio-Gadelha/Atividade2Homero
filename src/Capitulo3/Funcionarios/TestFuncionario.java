package Capitulo3.Funcionarios;

public class TestFuncionario {
    public static void main(String[] args) {
        Funcionario[] funcionarios = new Funcionario[2];

        funcionarios[0] = new FuncionarioCLT(3000);
        funcionarios[1] = new FuncionarioPJ(50, 80);

        for (Funcionario f : funcionarios) {
            System.out.println("Salário: R$ " + f.calculSalar());
        }
    }
}
