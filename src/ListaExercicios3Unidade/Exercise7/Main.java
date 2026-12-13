package ListaExercicios3Unidade.Exercise7;

public class Main {

    public static void main() {
        ProcessadorPagamento comPix = new ProcessadorPagamento(new PagamentoPix("financeiro@adh.org.br"));
        comPix.executar(150.00);

        ProcessadorPagamento comCartao = new ProcessadorPagamento(new PagamentoCartao("**** **** **** 4821"));
        comCartao.executar(320.50);

        // O chamador não sabe nem precisa saber se é Pix, Cartão ou Boleto
        FormaPagamento pagamento = new PagamentoPix("financeiro@adh.org.br");
        pagamento.processarPagamento(150.0);
    }
}
