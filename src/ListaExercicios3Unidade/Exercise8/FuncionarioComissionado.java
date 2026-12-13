package ListaExercicios3Unidade.Exercise8;

public class FuncionarioComissionado extends Funcionario {
    private final double salarioBase;
    private final double totalVendas;
    private final double percentualComissao; // ex.: 0.05 para 5%

    public FuncionarioComissionado(String nome, double salarioBase, double totalVendas, double percentualComissao) {
        super(nome);
        if (salarioBase < 0) {
            throw new IllegalArgumentException("Salário base não pode ser negativo.");
        }
        if (totalVendas < 0) {
            throw new IllegalArgumentException("Total de vendas não pode ser negativo.");
        }
        if (percentualComissao < 0) {
            throw new IllegalArgumentException("Percentual de comissão não pode ser negativo.");
        }
        this.salarioBase = salarioBase;
        this.totalVendas = totalVendas;
        this.percentualComissao = percentualComissao;
    }

    @Override
    public double calcularRemuneracao() {
        return salarioBase + (totalVendas * percentualComissao);
    }

}
