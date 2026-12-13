package ListaExercicios3Unidade.Exercise9;

import java.time.LocalDate;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        CalculadoraMulta calculadoraMulta = new CalculadoraMultaPadrao();
        BibliotecaService biblioteca = new BibliotecaService(calculadoraMulta);

        // 1. Cadastro de livros
        Livro livro1 = new Livro("Clean Code", "978-0132350884");
        Livro livro2 = new Livro("Estrutura de Dados com Java", "978-8535285048");
        biblioteca.cadastrarLivro(livro1);
        biblioteca.cadastrarLivro(livro2);

        System.out.println("--- Situação inicial ---");
        System.out.println(biblioteca.consultarSituacaoLivro(livro1));
        System.out.println(biblioteca.consultarSituacaoLivro(livro2));

        // 2. Registro de empréstimo (retirada em 01/12/2026 -> prevista para 15/12/2026)
        Usuario usuario = new Usuario("Emanuel Nogueira", "20251001");
        LocalDate dataRetirada = LocalDate.of(2026, 12, 1);
        Emprestimo emprestimo = biblioteca.registrarEmprestimo(
                usuario,
                dataRetirada,
                List.of(livro1, livro2)
        );

        System.out.println("\n--- Após registrar empréstimo ---");
        System.out.println(biblioteca.consultarSituacaoLivro(livro1));
        for (Emprestimo.ItemEmprestimo item : emprestimo.getItens()) {
            System.out.println(item.gerarInformacoes());
            System.out.println("--------------------");
        }

        // 3. Registro de devolução com 3 dias de atraso (entrega em 18/12/2026)
        LocalDate dataDevolucao = LocalDate.of(2026, 12, 18);
        biblioteca.registrarDevolucao(emprestimo, dataDevolucao);

        // Unboxing de Double -> double para exibição/comparação numérica direta
        double multaPaga = emprestimo.getMulta();

        System.out.println("\n--- Após registrar devolução ---");
        System.out.println(biblioteca.consultarSituacaoLivro(livro1));
        System.out.println(biblioteca.consultarSituacaoLivro(livro2));
        System.out.printf("Multa final calculada: R$ %.2f%n", multaPaga);
        System.out.println("Informação de entrega: " + emprestimo.obterInformacaoEntrega());
    }
}
