package ListaExercicios3Unidade.Exercise6;
/**
 * Exercício 6 - Validação e organização de cadastro
 * Aplicar Clean Code em um pequeno sistema de cadastro, com atenção à legibilidade, validação e
 * tratamento de erros.
 * O que desenvolver:
 * 28. Crie uma classe CadastroUsuario com nome, e-mail e idade.
 * 29. Implemente métodos separados para validar nome, e-mail e idade. Não concentre todas as
 * validações em um único método extenso.
 * 30. Garanta que a idade seja positiva e que o nome não esteja vazio.
 * 31. Organize a apresentação dos dados em um método específico.
 * 32. Utilize nomes claros, evite duplicação e não espalhe números ou textos fixos sem significado pelo
 * código.
 * 33. Trate entradas inválidas de maneira compreensível para quem utiliza o programa.
 * Desafio adicional:
 * Permita atualizar o e-mail e reutilize a validação já implementada, evitando duplicar código.
 * */
public class CadastroUsuario {
    private String nome;
    private String email;
    private int idade;


    public CadastroUsuario(String nome, String email, String idade) {
        if (validarNome(nome))
            this.nome = nome;

        if (validarEmail(email))
            this.email = email;

        if(validarIdade(idade))
            this.idade = Integer.parseInt(idade);
    }

    public CadastroUsuario(){};

    public void inserirNome(String nome){
        if( validarNome(nome) )
            this.nome=nome;
        else
            System.out.println("Não é possivel deixar o nome em branco");
    }

    public boolean validarNome(String nome){
        return nome!=null && !(nome.trim().isEmpty());
    }

    public void inserirIdade(String idade){
        if(validarIdade(idade))
            this.idade=Integer.parseInt(idade);
        else
            System.out.println("Idade invalida");
    }

    public boolean validarIdade(String idade) {
        return idade.matches("\\d+");
    }

    public void inserirEmail(String email){
        if(validarEmail(email))
            this.email=email;
        else
            System.out.println("E-mail invalido");
    }

    public boolean validarEmail(String email){
        return email.contains("@");
    }


    public String exibirDados(){
        return "Nome: "+ nome+"\n"+
                "E-mail: "+ email+"\n"+
                "idade: "+ idade+"\n";
    }


}
