package ListaExercicios3Unidade.Exercise3;

import java.util.ArrayList;


/**
 * Exercício 3 - Análise de notas
 * Utilizar classes Wrapper, conversão de String para tipos numéricos e operações com valores
 * encapsulados.
 * O que desenvolver:
 * 12. Crie uma classe Boletim que armazene as notas de um estudante em uma coleção
 * ArrayList<Double>.
 * 13. Implemente um método adicionarNota(String valor), que converta o texto recebido para Double e
 * armazene a nota.
 * 14. Implemente métodos para calcular a média, identificar a maior nota e identificar a menor nota.
 * 15. Valide as notas para aceitar somente valores entre 0 e 10. Trate entradas que não representem
 * números.
 * 16. Exiba as notas, a média, a maior nota e a menor nota.
 * Desafio adicional:
 * Permita que o usuário informe quantas notas
 *
 * */
public class Boletim {

    private ArrayList<Double> notas;

    public Boletim(){
        notas=new ArrayList<Double>();
    }


    public void adicionarNota(String nota){
        nota = nota.trim();
        System.out.println(nota);
        if(!isDouble(nota)){
            System.out.println("Nota invalida");
            return;
        }

        Double decimalNota= Double.valueOf(nota);

        if(decimalNota<-1 || decimalNota>11 ) {
            System.out.println("Valor invalido fora do intervalo de 0 a 10");
            return;
        }

        notas.add(decimalNota);
    }

    public boolean isDouble(String numero){
        if (!numero.matches("\\d+(\\.\\d+)?")) {
            return false;
        }else{
            return true;
        }
    }


    public double calcularMedia(){
        if(notas.isEmpty()){
            return 0;
        }
        double somatory=0;
        for(int i=0; i<notas.size(); i++){
            somatory+= notas.get(i).doubleValue();
        }

        return somatory/notas.size();


    }


    public double maiorNota(){

        if(notas.isEmpty()){
            System.out.println("Boletim sem notas");
            return 0;
        }

        double maiorNota=notas.get(0).doubleValue();
        double value;
        for(int i=1; i<notas.size(); i++){
            value=notas.get(i).doubleValue();
            if( maiorNota<value){
                maiorNota=value;
            }
        }

        return maiorNota;
    }

    public double menorNota(){

        if(notas.isEmpty()){
            System.out.println("Boletim sem notas");
            return 0;
        }

        double menorNota=notas.getFirst().doubleValue();
        double value;
        for(int i=1; i<notas.size(); i++){
            value=notas.get(i).doubleValue();
            if( menorNota>value){
                menorNota=value;
            }
        }

        return menorNota;
    }

    public String exibirNotas(){
        if(notas.isEmpty())
            return " ";

        String textoNotas=" ";
        for (int i=0; i<notas.size(); i++){
            textoNotas+=notas.get(i);
        }

        return textoNotas;
    }
}
