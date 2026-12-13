package ListaExercicios3Unidade.Exercise1;


import monitoria27_10.Conta;

/**
 * Praticar a criação de uma classe interna não estática e compreender como ela acessa os membros da
 * classe externa.
 *
 * O que desenvolver:
 * 1. Crie a classe externa Contato, com os atributos nome e telefone.
 * 2. Dentro de Contato, crie uma classe interna chamada InformacaoAdicional, com os atributos
 * endereco e observacao.
 * 3. A classe interna deve possuir um método exibirDados() que apresente os dados da informação
 * adicional e também o nome do contato, acessando-o diretamente.
 * 4. Crie os métodos necessários para cadastrar e exibir os dados. No programa principal, instancie um
 * Contato e, a partir dele, instancie InformacaoAdicional.
 * 5. Demonstre que a classe interna consegue acessar o atributo nome da classe externa.
 *
 * Desafio adicional:
 * Acrescente um segundo contato, cada um com sua própria informação adicional, e explique por que
 * cada objeto interno está associado a um objeto Contato.
 *
 * */
public class Contato {
    private String nome, telefone;
    InformacaoAdicional info;

    public Contato(String nome, String telefone){
        this.nome=nome;
        this.telefone=telefone;
    }

    class InformacaoAdicional{
        private String endereco, observacao;

        public InformacaoAdicional(String endereco, String observacao) {
            this.endereco = endereco;
            this.observacao = observacao;
        }


        public String exibirDados(){
            return "nome: " + nome +"\n"+
                    "telefone: " +telefone+"\n"+
                    "endereço: " +endereco+"\n"+
                    "observação: " +observacao+"\n";
        }
    }
}
