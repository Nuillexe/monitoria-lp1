package ListaExercicios3Unidade.Exercise8;

public class FuncionarioAssalariado extends Funcionario {
    private final double salarioMensal;

    public FuncionarioAssalariado(String nome, double salarioMensal) {
        super(nome);
        if (salarioMensal <= 0) {
            throw new IllegalArgumentException("Salário mensal deve ser maior que zero.");
        }
        this.salarioMensal = salarioMensal;
    }

    @Override
    public double calcularRemuneracao() {
        return salarioMensal;
    }
}