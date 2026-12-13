package ListaExercicios3Unidade.Exercise8;

public class ResumoPagamentoService {
    static public String gerarResumo(Funcionario funcionario) {
        if (funcionario == null) {
            throw new IllegalArgumentException("Funcionário não pode ser nulo.");
        }
        double valor = funcionario.calcularRemuneracao();
        return String.format("Funcionário: %s | Remuneração: R$ %.2f", funcionario.getNome(), valor);
    }

    static public void imprimirResumo(Funcionario funcionario) {
        System.out.println(gerarResumo(funcionario));
    }
}

