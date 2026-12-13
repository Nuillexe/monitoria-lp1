package ListaExercicios3Unidade.Exercise9;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class BibliotecaService {
    private final List<Livro> catalogo = new ArrayList<>();
    private final CalculadoraMulta calculadoraMulta;

    public BibliotecaService(CalculadoraMulta calculadoraMulta) {
        if (calculadoraMulta == null) {
            throw new IllegalArgumentException("Calculadora de multa é obrigatória.");
        }
        this.calculadoraMulta = calculadoraMulta;
    }

    public void cadastrarLivro(Livro livro) {
        if (livro == null) {
            throw new IllegalArgumentException("Livro não pode ser nulo.");
        }
        catalogo.add(livro);
    }

    public Emprestimo registrarEmprestimo(Usuario usuario, LocalDate dataRetirada, List<Livro> livros) {
        return new Emprestimo(usuario, dataRetirada, livros);
    }

    public void registrarDevolucao(Emprestimo emprestimo, LocalDate dataEntrega) {
        if (emprestimo == null) {
            throw new IllegalArgumentException("Empréstimo não pode ser nulo.");
        }
        emprestimo.registrarDevolucao(dataEntrega, calculadoraMulta);
    }

    public String consultarSituacaoLivro(Livro livro) {
        if (livro == null) {
            throw new IllegalArgumentException("Livro não pode ser nulo.");
        }
        return livro.consultarSituacao();
    }
}