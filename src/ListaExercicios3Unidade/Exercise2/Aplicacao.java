package ListaExercicios3Unidade.Exercise2;
/*
* /*
Exercício 2 - Configurações de uma aplicação
Praticar a diferença entre classe interna não estática e classe interna estática.
O que desenvolver:
6. Crie a classe Aplicacao com os atributos nomeAplicacao e versao.
7. Dentro dela, crie uma classe interna estática chamada ConfiguracaoPadrao, com constantes para o
tema padrão e o idioma padrão.
8. Crie também uma classe interna não estática chamada Sessao, com o atributo usuario e um método
exibirResumo() que mostre o usuário e o nome da aplicação.
9. No programa principal, acesse os dados de ConfiguracaoPadrao sem criar um objeto Aplicacao.
10. Crie um objeto Aplicacao e, a partir dele, crie um objeto Sessao. Exiba o resumo da sessão.
11. Registre, em comentários ou em um pequeno texto, a diferença observada na instanciação das
duas classes internas.
Desafio adicional:
Acrescente à classe ConfiguracaoPadrao um método que exiba todas as configurações disponíveis.
*/

public class Aplicacao {
    private String nomeAplicacao;
    private String versao;

    public Aplicacao(String nomeAplicacao, String versao) {
        this.nomeAplicacao = nomeAplicacao;
        this.versao = versao;
    }


    static class ConfiguracaoPadrao{
        public static final String temaPadrao="Education";
        public static final String idiomaPadrao="Ingles";

        public static void exibirConfiguraçoes(){
            System.out.println("Configuração Padrão" +"\n"+
                    "Tema Padrão: "+ temaPadrao+"\n"+
                    "Idioma Padrão: "+ idiomaPadrao);

        }
    }

    class Sessao{
        String usuario;

        public Sessao(String usuario) {
            this.usuario = usuario;
        }

        String exibirResumo(){
            return "Sessão"+
                    "\n"+"Usuario: " + usuario +"\n"+
                    "Aplicação: "+nomeAplicacao;
        }
    }
}


/**
 * A classe interna estatica ela n precisa que a classe externa seja estanciada pra exixtir, e ela pode ser acessada por
 * todas as instancias das classes externas
 * Ja a classe interna não estatica ela precisa que de uma instancia da classa externa pra existir
 */
