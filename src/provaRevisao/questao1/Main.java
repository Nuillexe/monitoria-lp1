package provaRevisao.questao1;

import java.util.DuplicateFormatFlagsException;
import java.util.Scanner;

/***
 * Na classe Main: (a) invoque Evento.ConfiguracaoEvento.exibirConfiguracoesPadrao() sem
 * instanciar Evento; (b) instancie um Evento e crie ao menos uma Inscricao a partir dele; (c)
 * demonstre, identificando com comentários no código, um exemplo de autoboxing, um de unboxing,
 * uma conversão de String para Integer ou Double e uma comparação entre dois objetos Integer
 * usando .equals(), explicando por que não se deve utilizar == nesse caso
 *
 */

public class Main {
    static void main() {
        Evento.ConfiguracaoEvento.exibirConfiguracoesPadrao();

        Scanner sc= new Scanner(System.in);

        String valorDIgitado= sc.nextLine();
        Double preco= receberPreco(valorDIgitado); //auto unboxing
        //double preco= receberPreco(valorDIgitado).doubleValue(); // unboxing


        Evento ev1= new Evento("Festival",200);
        Evento.Inscricao inc1=  ev1. new Inscricao("Alan",2);


    }

    static public Double receberPreco(String numero){
        if(precoEValido(numero)){
            return Double.parseDouble(numero);
        }else{
            System.out.println("Parametro innvalido, preço salvo como 0");
            return 0.0;//autoboxing
        }
    }

    static boolean precoEValido(String numero){//  \\d+
        if(numero.matches("\\d+(\\d+)?")){
            double numeroDecimal= Double.parseDouble(numero);
            if(numeroDecimal>1){
                return true;
            }
        }

        return false;
    }

}
