package ListaExercicios3Unidade.Exercise4;

import java.io.DataOutput;

/**
 * Praticar boxing, unboxing e métodos das classes Wrapper em situações comuns de programação.
 * O que desenvolver:
 * 17. Crie a classe Produto com os atributos nome, quantidade (Integer) e preco (Double).
 * 18. Implemente um método que receba quantidade e preço como valores primitivos int e double e os
 * armazene nos atributos Wrapper.
 * 19. Implemente um método calcularValorEstoque() que multiplique a quantidade pelo preço, realizando
 * o unboxing quando necessário.
 * 20. Crie uma rotina que receba valores numéricos como String e utilize métodos das classes Integer e
 * Double para convertê-los.
 * 21. Demonstre no código exemplos de autoboxing e autounboxing, identificando-os por comentários.
 * 22. Compare dois objetos Integer usando equals() e explique por que não se deve utilizar == para
 * comparar valores numéricos de objetos.
 *
 */
public class Produto {
    private String nome;
    private Integer quantidade;
    private Double preco;
    private Integer id;
    public Produto(String nome,int quantidade, double preco, int id){
        this.quantidade = quantidade; // autoboxing
        this.preco = preco;      //autoboxing
        /* this.quantidade= Integer.valueOf(quantidade); boxing
          this.preco= Double.valueOf(preco); boxing*/
        this.nome=nome;//autoboxing
        this.id=id;//autoboxing
    }

    public double calcularValorEstoque(){
        if(quantidade<0){
            return 0;
        }
        return preco * quantidade; //boxing
    }

    public void setQuantidade(String quantidade){
        quantidade=quantidade.trim();//o trim() Retira os espaços das strings
        if(!quantidade.matches("-?\\d+")){
            System.out.println("Quantidade invalida");
            return;
        }
        this.quantidade= Integer.valueOf(quantidade);//autoboxing
    }

    public void setPreco(String preco) {
        preco = preco.trim();
        if (!preco.matches("\\d+(\\.\\d+)?")){
            System.out.println("Preco Invalido");
            return;
        }

        double doblePreco= Double.parseDouble(preco);
        this.preco=Double.valueOf(doblePreco);//boxing
    }

    public boolean IdEQuantidadeSaoIguais(){
        //if(id == quantidade) Forma incorreta porque compara as posiçoes de memoria que serão diferentes
        if(id.equals(quantidade)){// Forma correta porque compara os valores
            return true;
        }
        return false;
    }
}
