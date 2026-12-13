package ListaExercicios3Unidade.Exercise3;

import java.util.Scanner;

public class Main {
    public static void main(String args[]) {
        Scanner sc= new Scanner(System.in);
        Boletim boletim= new Boletim();

        System.out.println("Deseja aicionar quantas notas?");

        int numeroDeNotas= sc.nextInt();
        sc.nextLine();///corrigindo bug do nextInt
        String nota;

        System.out.println("Pode começar a adicionar as notas");
        for(int i =0; i< numeroDeNotas; i++){
            nota=sc.nextLine();
            boletim.adicionarNota(nota);
        }

        System.out.println("Estatisticas" + "\n" +
                "Notas: "+ boletim.exibirNotas()+"\n"+
                "Maior nota: "+ boletim.maiorNota() +"\n" +
                "Menor nota: "+ boletim.menorNota()+ "\n" +
                "Media:"+ boletim.calcularMedia());

    }
}
