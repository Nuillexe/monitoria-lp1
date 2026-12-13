package ListaExercicios3Unidade.Exercise2;

public class Main {

    public static void main(String[] args) {
        System.out.println("Configuraçoes padroes das aplicaçãoes");
        System.out.println("Idioma Padrao: "+Aplicacao.ConfiguracaoPadrao.idiomaPadrao);
        System.out.println("Tema Padrao: "+ Aplicacao.ConfiguracaoPadrao.temaPadrao);

        Aplicacao app1= new Aplicacao("app1", "1.0");
        Aplicacao.Sessao s1= app1.new Sessao("Emanuel");

        System.out.println(s1.exibirResumo());
        Aplicacao.ConfiguracaoPadrao.exibirConfiguraçoes();

    }
}
