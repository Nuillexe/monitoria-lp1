package ListaExercicios3Unidade.Exercise8;



public abstract class Funcionario {
    private final String nome;

    protected Funcionario(String nome) {
        if (nome == null || nome.isBlank()) {
            System.out.println("nome invalido, o nome será salvo como \"\" ");
        }
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public abstract double calcularRemuneracao();

}