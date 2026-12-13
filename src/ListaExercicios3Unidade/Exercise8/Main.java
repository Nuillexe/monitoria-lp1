package ListaExercicios3Unidade.Exercise8;

public class Main {
    public static void main(String[] args) {
        Funcionario ana = new FuncionarioHorista("Ana Clara", 45.0, 120.0);
        Funcionario lucas = new FuncionarioAssalariado("Lucas Mendes", 4200.0);

        ResumoPagamentoService.imprimirResumo(ana);
        ResumoPagamentoService.imprimirResumo(lucas);
    }
}

/**
 * SRP (Single Responsibility Principle): Cada classe concentra uma responsabilidade clara. FuncionarioHorista e FuncionarioAssalariado conhecem apenas suas próprias regras de cálculo; ResumoPagamentoService cuida apenas de formatar/exibir o resumo com base no valor calculado.
 *
 * OCP (Open/Closed Principle): Novos regimes de remuneração são adicionados criando novas subclasses de Funcionario, sem alterar ResumoPagamentoService nem adicionar ramificações condicionais por tipo.
 *
 * LSP (Liskov Substitution Principle): Qualquer instância de FuncionarioHorista ou FuncionarioAssalariado pode substituir Funcionario em ResumoPagamentoService sem quebrar contratos, lançar exceções inesperadas ou exigir verificações especiais do chamador.
 *
 * DIP (Dependency Inversion Principle): ResumoPagamentoService depende da abstração Funcionario (e de seu método abstrato calcularRemuneracao()), em vez de depender de classes concretas como FuncionarioHorista ou FuncionarioAssalariado.
 *
 * Sobre o ISP (Interface Segregation Principle): Embora o enunciado peça foco em SRP, OCP, LSP e DIP, o cuidado de colocar apenas calcularRemuneracao() e getNome() na abstração — sem empurrar métodos específicos como calcularComissao() ou getHorasExtras() para todos os funcionários — evita forçar subclasses a implementarem operações que não lhes cabem.
 *
 *
 *
 * S — Single Responsibility: cada classe tem um único motivo para mudar.
 * O — Open/Closed: aberto para extensão, fechado para alteração no código existente.
 * L — Liskov Substitution: subtipos podem substituir o tipo base sem quebrar o comportamento.
 * I — Interface Segregation: interfaces enxutas e específicas, sem obrigar métodos inúteis.
 * D — Dependency Inversion: depender de abstrações, não de implementações concretas.
 */