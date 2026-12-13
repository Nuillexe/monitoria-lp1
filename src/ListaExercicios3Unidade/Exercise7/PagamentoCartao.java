package ListaExercicios3Unidade.Exercise7;


public class PagamentoCartao implements FormaPagamento {
    private final String numeroMascarado;

    public PagamentoCartao(String numeroMascarado) {
        if (numeroMascarado == null || numeroMascarado.isBlank()) {
            throw new IllegalArgumentException("Número do cartão é obrigatório.");
        }
        this.numeroMascarado = numeroMascarado;
    }

    @Override
    public void processarPagamento(double valor) {
        validarValor(valor);
        System.out.printf("Processando R$ %.2f no cartão (%s)... Pagamento aprovado.%n", valor, numeroMascarado);
    }

    private void validarValor(double valor) {
        if (valor <= 0) {
            throw new IllegalArgumentException("O valor do pagamento deve ser maior que zero.");
        }
    }
}