package ListaExercicios3Unidade.Exercise7;

public class PagamentoPix implements FormaPagamento {
    private final String chavePix;

    public PagamentoPix(String chavePix) {
        if (chavePix == null || chavePix.isBlank()) {
            throw new IllegalArgumentException("Chave Pix é obrigatória.");
        }
        this.chavePix = chavePix;
    }

    @Override
    public void processarPagamento(double valor) {
        validarValor(valor);
        System.out.printf("Gerando cobrança Pix de R$ %.2f para a chave [%s]... Pix confirmado.%n", valor, chavePix);
    }

    private void validarValor(double valor) {
        if (valor <= 0) {
            throw new IllegalArgumentException("O valor do pagamento deve ser maior que zero.");
        }
    }
}
