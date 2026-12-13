package provaRevisao.questao1;

public class Evento {
    private final String nomeEvento;
    private final Double precoIngresso;

    public Evento(String nomeEvento, double precoIngresso) {
        this.nomeEvento=inserirNome(nomeEvento);
        this.precoIngresso =inserirPreco(precoIngresso); //autoboxing
    }

    public String inserirNome(String nome){
        if (nomeEValido(nomeEvento)){
            return nomeEvento;
        }else {
            System.out.println("Nome invalido, então nome salvo como \" \"");
            return " ";
        }
    }

    boolean nomeEValido(String nome){
        if(nome!=null)
            return true;

        return false;
    }

    public double inserirPreco(double preco){
        if(precoEValido(preco)){
            return preco;
        }else{
            System.out.println("Preço inserido não é valido, portanto ele foi salvo como 0");
            return 0;
        }
    }

    boolean precoEValido(double preco){
        if(preco>0)
            return true;
        else
            return false;
    }

    public String getNomeEvento() {
        return nomeEvento;
    }

    public Double getPrecoIngresso() {
        return precoIngresso;
    }

   class ConfiguracaoEvento{
        public static final String LOCAL_PADRAO ="Auditório Central";
        public static final Integer CAPACIDADE_MAXIMA = 200;

        public static String gerarInformaçoesDaConfiguracaoPadrao(){
            return String.format("LOCAL_PADRAO: %s\n",
                                "CAPACIDADE_MAXIMA: %s \n", LOCAL_PADRAO, CAPACIDADE_MAXIMA);
        }

        public static void exibirConfiguracoesPadrao(){
            System.out.println(gerarInformaçoesDaConfiguracaoPadrao());
        }

        void ola_mundo(){

        }
    }

    class Inscricao{
        private final String participante ;
        private final Integer quantidadeIngressos;

        public Inscricao(String participante, Integer quantidadeIngressos) {
            this.participante = inserirParticipante(participante);
            this.quantidadeIngressos = inserirQuantidade(quantidadeIngressos);
        }

        public int inserirQuantidade(int quantidade) {
            if (quantidade>=1){
                return quantidade;
            }else{
                System.out.println("Quantidade invalida, quantidade salva como 1");
                return 1;
            }
        }
        boolean quantidadeEValido(int quantidade){
            if(quantidade>=0)
                return true;
            else
                return false;
        }

        public String inserirParticipante(String participante){
            if (participanteEValido(participante)){
                return participante;
            }else {
                System.out.println("Nome invalido, então nome salvo como \" \"");
                return " ";
            }
        }

        boolean participanteEValido(String participante){
            if(participante!=null)
                return true;

            return false;
        }

        public Double calcularTotal(){
            return precoIngresso * quantidadeIngressos;
        }

        public void exibirResumo(){
            System.out.println(gerarResumo());
        }

        public String gerarResumo(){
            return "Nome do Evento: "+ nomeEvento +"\n"+
                    "participante"+ participante+"\n"+
                    "Quantidade Ingressos"+ quantidadeIngressos+"\n"+
                    "Total Calculado: "+ calcularTotal();
        }
    }
}

