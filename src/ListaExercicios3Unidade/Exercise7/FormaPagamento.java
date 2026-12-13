package ListaExercicios3Unidade.Exercise7;

/**
 * Exercício 7 - Sistema de formas de pagamento
 * Aplicar abstrações e os princípios de responsabilidade única, aberto/fechado e inversão de
 * dependência, com base no S.O.L.I.D.
 * O que desenvolver:
 * 34. Crie uma interface FormaPagamento com um método processarPagamento(double valor).
 * 35. Implemente as classes PagamentoCartao, PagamentoPix e PagamentoBoleto, cada uma
 * responsável por sua própria forma de processar o pagamento.
 * 36. Crie a classe ProcessadorPagamento, que deve receber uma implementação de FormaPagamento
 * e solicitar o processamento, sem depender diretamente das classes concretas.
 * 37. Demonstre o funcionamento com pelo menos duas formas de pagamento.
 * 38. Explique, com base no código, como a solução atende aos princípios SRP, OCP e DIP.
 * Desafio adicional:
 * Implemente uma nova forma de pagamento sem modificar o código da classe ProcessadorPagamento.
 * Explique por que isso demonstra o princípio aberto/fechado.
 */

public interface FormaPagamento {

    void processarPagamento(double valor);

}
