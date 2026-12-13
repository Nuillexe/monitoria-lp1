package ListaExercicios3Unidade.Exercise7;

public class PagamentoBoleto implements FormaPagamento {
    private final String linhaDigitavel;

    public PagamentoBoleto(String linhaDigitavel) {
        if (linhaDigitavel == null || linhaDigitavel.isBlank()) {
            throw new IllegalArgumentException("Linha digitável é obrigatória.");
        }
        this.linhaDigitavel = linhaDigitavel;
    }

    @Override
    public void processarPagamento(double valor) {
        validarValor(valor);
        System.out.printf("Emitindo boleto de R$ %.2f (linha: %s)... Aguardando compensação.%n", valor, linhaDigitavel);
    }

    private void validarValor(double valor) {
        if (valor <= 0) {
            throw new IllegalArgumentException("O valor do pagamento deve ser maior que zero.");
        }
    }
}