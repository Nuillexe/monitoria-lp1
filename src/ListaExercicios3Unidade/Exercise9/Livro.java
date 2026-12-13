package ListaExercicios3Unidade.Exercise9;

public class Livro {
    private final String nome;
    private final String isbn;
    private boolean isEmprestado;

    public Livro(String nome, String isbn) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome do livro é obrigatório.");
        }
        if (isbn == null || isbn.isBlank()) {
            throw new IllegalArgumentException("ISBN é obrigatório.");
        }
        this.nome = nome;
        this.isbn = isbn;
        this.isEmprestado = false;
    }

    public String getNome() {
        return nome;
    }

    public String getIsbn() {
        return isbn;
    }

    public boolean isEmprestado() {
        return isEmprestado;
    }

    public void emprestar() {
        if (this.isEmprestado) {
            throw new IllegalStateException("Livro já está emprestado: " + nome);
        }
        this.isEmprestado = true;
    }

    public void devolver() {
        if (!this.isEmprestado) {
            throw new IllegalStateException("Livro já consta como disponível: " + nome);
        }
        this.isEmprestado = false;
    }

    public String consultarSituacao() {
        return isEmprestado
                ? String.format("Livro '%s' (ISBN: %s) -> EMPRESTADO", nome, isbn)
                : String.format("Livro '%s' (ISBN: %s) -> DISPONÍVEL", nome, isbn);
    }
}