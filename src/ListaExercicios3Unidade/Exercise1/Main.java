package ListaExercicios3Unidade.Exercise1;



public class Main {

    public static void main() {
        Contato contatinho1= new Contato("EManuel", "777777777");
        Contato.InformacaoAdicional info1=contatinho1.new InformacaoAdicional("casa","amigo");

        Contato contatinho2= new Contato("FUlana","999999999");
        Contato.InformacaoAdicional info2= contatinho2.new InformacaoAdicional("predio", "amiga" );
/*Cada objeto da classe interna InformaçãoAdicional ficassociada ao objeto cCOntato que a criou. isso ocorre porque
classe internas não estaticas mantem uma referencia a instancia da clase externa. Dessa forma a classe interna pode receber atributos da classe Contato se acessalos diretamente*/

    }
}
