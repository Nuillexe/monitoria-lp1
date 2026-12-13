package ListaExercicios3Unidade.Exercise9;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Emprestimo {
    private static final Integer PRAZO_ENTREGA_DIAS = 14;

    private final Usuario usuario;
    private final LocalDate dataDeRetirada;
    private final LocalDate dataDeDevolucaoPrevista;
    private LocalDate dataDaEntrega;
    private Double multa;
    private final List<ItemEmprestimo> itens = new ArrayList<>();

    public Emprestimo(Usuario usuario, LocalDate dataDeRetirada, List<Livro> livros) {
        if (usuario == null) {
            throw new IllegalArgumentException("Usuário é obrigatório.");
        }
        if (dataDeRetirada == null) {
            throw new IllegalArgumentException("Data de retirada é obrigatória.");
        }
        if (livros == null || livros.isEmpty()) {
            throw new IllegalArgumentException("É necessário informar ao menos um livro.");
        }

        this.usuario = usuario;
        this.dataDeRetirada = dataDeRetirada;
        // Unboxing de PRAZO_ENTREGA_DIAS (Integer -> int) para somar dias
        this.dataDeDevolucaoPrevista = dataDeRetirada.plusDays(PRAZO_ENTREGA_DIAS);
        this.multa = 0.0;

        for (Livro livro : livros) {
            livro.emprestar();
            this.itens.add(new ItemEmprestimo(livro));
        }
    }

    public void registrarDevolucao(LocalDate dataEntregaReal, CalculadoraMulta calculadoraMulta) {
        if (dataEntregaReal == null) {
            throw new IllegalArgumentException("Data de entrega não pode ser nula.");
        }
        if (dataEntregaReal.isBefore(dataDeRetirada)) {
            throw new IllegalArgumentException("Data de entrega não pode ser anterior à retirada.");
        }
        if (this.dataDaEntrega != null) {
            throw new IllegalStateException("Este empréstimo já foi devolvido.");
        }
        if (calculadoraMulta == null) {
            throw new IllegalArgumentException("Calculadora de multa é obrigatória.");
        }

        this.dataDaEntrega = dataEntregaReal;

        long diasAtrasoLong = ChronoUnit.DAYS.between(dataDeDevolucaoPrevista, dataEntregaReal);
        int atrasoInt = diasAtrasoLong > 0 ? (int) diasAtrasoLong : 0;

        // Autoboxing explícito de int -> Integer para passar ao método da interface
        Integer diasAtrasoWrapper = Integer.valueOf(atrasoInt);
        this.multa = calculadoraMulta.calcularMulta(diasAtrasoWrapper);

        for (ItemEmprestimo item : itens) {
            item.livro.devolver();
        }
    }

    public String obterInformacaoEntrega() {
        if (dataDaEntrega == null) {
            return "Ainda não entregue";
        }
        return dataDaEntrega.toString();
    }

    public Double getMulta() {
        return multa;
    }

    public List<ItemEmprestimo> getItens() {
        return Collections.unmodifiableList(itens);
    }

    public class ItemEmprestimo {
        private final Livro livro;

        public ItemEmprestimo(Livro livro) {
            if (livro == null) {
                throw new IllegalArgumentException("Livro do item não pode ser nulo.");
            }
            this.livro = livro;
        }

        public Livro getLivro() {
            return livro;
        }

        // Acessa diretamente os dados do empréstimo externo (usuario, datas e multa)
        public String gerarInformacoes() {
            String informacaoEntrega = obterInformacaoEntrega();
            return String.format(
                    "Livro: %s%nISBN: %s%nUsuário: %s%nRetirada: %s%nDevolução prevista: %s%nEntrega: %s%nMulta atual do empréstimo: R$ %.2f",
                    livro.getNome(),
                    livro.getIsbn(),
                    usuario.getNome(),
                    dataDeRetirada,
                    dataDeDevolucaoPrevista,
                    informacaoEntrega,
                    multa
            );
        }
    }
}