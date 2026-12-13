package ListaExercicios3Unidade.Exercise8;

public class FuncionarioHorista extends Funcionario {
    private final double valorHora;
    private final double horasTrabalhadas;

    public FuncionarioHorista(String nome, double valorHora, double horasTrabalhadas) {
        super(nome);
        if (valorHora <= 0) {
            throw new IllegalArgumentException("Valor da hora deve ser maior que zero.");
        }
        if (horasTrabalhadas < 0) {
            throw new IllegalArgumentException("Horas trabalhadas não podem ser negativas.");
        }
        this.valorHora = valorHora;
        this.horasTrabalhadas = horasTrabalhadas;
    }

    @Override
    public double calcularRemuneracao() {
        return valorHora * horasTrabalhadas;
    }
}