package ListaExercicios3Unidade.Exercise7;

public class ProcessadorPagamento {

    private final FormaPagamento formaPagamento;

    public ProcessadorPagamento(FormaPagamento formaPagamento) {
        if (formaPagamento == null) {
            throw new IllegalArgumentException("Forma de pagamento não pode ser nula.");
        }
        this.formaPagamento = formaPagamento;
    }

    public void executar(double valor) {
        formaPagamento.processarPagamento(valor);
    }

}
